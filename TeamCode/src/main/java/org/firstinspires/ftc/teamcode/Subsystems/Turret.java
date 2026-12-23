package org.firstinspires.ftc.teamcode.Subsystems;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDController;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.Constants.TurretConstants;

public class Turret extends SubsystemBase {
    private final ServoEx azimuthLeft, azimuthRight; // Five turn servo
    private final MotorEx shooter;
    private final PIDController shooterPid;
    private double filteredRpm = 0;
    private double lastPidDelta = 0;
    private double lastError = 0;
    private double currentTarget;
    public String turretMode = "rest";

    public Turret(HardwareMap hardwareMap) {
        azimuthLeft = new ServoEx(hardwareMap, "azimuthLeft", 1800);
        azimuthRight = new ServoEx(hardwareMap, "azimuthRight", 1800);

        shooter = new MotorEx(hardwareMap, "shooter"); shooter.setRunMode(MotorEx.RunMode.RawPower);

        shooterPid = new PIDController(TurretConstants.k_P, TurretConstants.k_I, TurretConstants.k_D);

        currentTarget = TurretConstants.FRONT_AIM;
    }

    public void setServoDegrees(double degrees) {
        azimuthLeft.set(degrees);
        azimuthRight.set(degrees);
    }

    public void setAzimuthPosition(double angle) {
        azimuthLeft.set(angle*TurretConstants.AZIMUTH_GEAR_RATIO);
        azimuthRight.set(angle*TurretConstants.AZIMUTH_GEAR_RATIO);
    }

    public double getAzimuthPosition() {
        return azimuthLeft.get() / TurretConstants.AZIMUTH_GEAR_RATIO;
    }

    public void shoot(int rpm) {
        double tps = (rpm * TurretConstants.TICKS_TO_REVOLUTION) / 60.0;
        shooter.setVelocity(-tps);
    }

    public double getShooterRPM() {
        return shooter.getVelocity() * 60.0 / TurretConstants.TICKS_TO_REVOLUTION;
    }

    public double getFilteredShooterRPM() {
        return filteredRpm;
    }

    public double getShooterPower() {
        return shooter.motorEx.getPower();
    }

    public void initPID() {
        shooterPid.setPID(TurretConstants.k_P, TurretConstants.k_I, TurretConstants.k_D);
    }

    public void shootPID(int rpm) {
        shootPID((double) rpm);
    }

    public boolean isShooting() {
        return getShooterRPM() != 0;
    }

    public void shootPID(double rpm) {

        if (rpm == 0) {
            shooterPid.reset();
            filteredRpm = 0;
            lastPidDelta = 0;
            lastError = 0;
            shooter.set(0);
            return;
        }

        // Apply live FTC Dashboard tuning values instantly on every loop iteration
        shooterPid.setPID(TurretConstants.k_P, TurretConstants.k_I, TurretConstants.k_D);

        // Get the current power being supplied to the motor at the start of the cycle
        double currentPower = Math.abs(shooter.motorEx.getPower());

        double rawRpm = Math.abs(getShooterRPM());
        // Exponential moving average filter to smooth out quantization steps (motor.getVelocity returns steps of 20)
        filteredRpm = 0.7 * filteredRpm + 0.3 * rawRpm;

        double targetMagnitude = Math.abs(rpm);
        lastError = targetMagnitude - filteredRpm;
        
        // PID output calculates the power adjustment (delta) based on RPM error (scaled for power space)
        double pidDelta = 0.001 * shooterPid.calculate(filteredRpm, targetMagnitude);
        lastPidDelta = pidDelta;

        // Desired power builds directly upon current power + PID delta
        double desiredPower = currentPower + pidDelta;

        double totalPower = Math.min(1.0, Math.max(0.0, desiredPower));
        double signedPower = Math.copySign(totalPower, rpm);

        shooter.set(-signedPower);
    }

    public void changeTarget() {
        if (currentTarget == TurretConstants.FRONT_AIM) {
            currentTarget = TurretConstants.BACK_AIM;
        } else {
            currentTarget = TurretConstants.FRONT_AIM;
        }
    }

    public double getCurrentTarget() {
        return currentTarget;
    }

    public void adjustTarget(double delta) {
        currentTarget += delta;
    }

    public void autoAim(TelemetryPacket m_telemetry) {
        double orientation = ((Chassis.get_yaw() % 360) + 360) % 360;
        double goalAngle = currentTarget;

        double lowerLimit = 82, upperLimit = 360;
        goalAngle = goalAngle - orientation;
        while (goalAngle < 40) {
            goalAngle += 360;
        }
        while (goalAngle > 401) {
            goalAngle -= 360;
        }

        // This value gets clamped to the limits
        setAzimuthPosition(Math.max(lowerLimit, Math.min(goalAngle, upperLimit)));
        m_telemetry.put("Turret Goal:", goalAngle);
        m_telemetry.put("Robot Orientation:", orientation);
    }
}