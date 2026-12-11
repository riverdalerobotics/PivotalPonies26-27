package org.firstinspires.ftc.teamcode.Subsystems;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDController;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;
import org.firstinspires.ftc.teamcode.Constants.TurretConstants;

public class Turret extends SubsystemBase {
    private final ServoEx azimuthLeft, azimuthRight; // Five turn servo
    private final MotorEx shooterLeft, shooterRight;
    private double currentTarget;
    public String turretMode = "rest";

    public Turret(HardwareMap hardwareMap) {
        azimuthLeft = new ServoEx(hardwareMap, "azimuthLeft", 1800);
        azimuthRight = new ServoEx(hardwareMap, "azimuthRight", 1800);

        shooterRight = new MotorEx(hardwareMap, "shooterRight"); shooterRight.setRunMode(MotorEx.RunMode.VelocityControl);
        shooterLeft = new MotorEx(hardwareMap, "shooterLeft"); shooterLeft.setRunMode(MotorEx.RunMode.VelocityControl);
        shooterRight.setBuffer(1.0);
        shooterLeft.setBuffer(1.0);
        shooterRight.setVeloCoefficients(TurretConstants.RIGHT_P, TurretConstants.RIGHT_I, TurretConstants.RIGHT_D);
        shooterRight.setFeedforwardCoefficients(TurretConstants.RIGHT_S, TurretConstants.RIGHT_V);
        shooterLeft.setVeloCoefficients(TurretConstants.LEFT_P, TurretConstants.LEFT_I, TurretConstants.LEFT_D);
        shooterLeft.setFeedforwardCoefficients(TurretConstants.LEFT_S, TurretConstants.LEFT_V);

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
        shooterLeft.setVelocity(tps);
        shooterRight.setVelocity(-tps);
    }

    public double getShooterRPM() {
        return shooterRight.getVelocity() * 60.0 / TurretConstants.TICKS_TO_REVOLUTION;
    }

    public void changeTarget() {
        if (currentTarget == TurretConstants.FRONT_AIM) {
            currentTarget = TurretConstants.BACK_AIM;
        } else {
            currentTarget = TurretConstants.FRONT_AIM;
        }
    }

    public void autoAim(TelemetryPacket m_telemetry) {
        double orientation = ((Chassis.get_yaw() % 360) + 360) % 360;
        double goalAngle = currentTarget;

        double lowerLimit = 82, upperLimit = 265;
        goalAngle = goalAngle - orientation;
        while (goalAngle < 0) {
            goalAngle += 360;
        }
        while (goalAngle > 361) {
            goalAngle -= 360;
        }

        // This value gets clamped to the limits
        setAzimuthPosition(Math.max(lowerLimit, Math.min(goalAngle, upperLimit)));
        m_telemetry.put("Turret Goal:", goalAngle);
        m_telemetry.put("Robot Orientation:", orientation);
    }
}