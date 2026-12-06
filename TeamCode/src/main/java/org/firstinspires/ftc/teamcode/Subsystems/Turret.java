package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDController;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;
import org.firstinspires.ftc.teamcode.Constants.TurretConstants;

public class Turret extends SubsystemBase {
    private final ServoEx azimuthLeft, azimuthRight; // Five turn servo
    private PIDController leftController, rightController;
    private final MotorEx shooterLeft, shooterRight;

    public Turret(HardwareMap hardwareMap) {
        azimuthLeft = new ServoEx(hardwareMap, "azimuthLeft", 1800);
        azimuthRight = new ServoEx(hardwareMap, "azimuthRight", 1800);

        shooterRight = new MotorEx(hardwareMap, "shooterRight"); shooterRight.setRunMode(MotorEx.RunMode.VelocityControl);
        shooterLeft = new MotorEx(hardwareMap, "shooterLeft"); shooterLeft.setRunMode(MotorEx.RunMode.VelocityControl);
        shooterRight.setVeloCoefficients(TurretConstants.RIGHT_P, TurretConstants.RIGHT_I, TurretConstants.RIGHT_D);
        shooterRight.setFeedforwardCoefficients(TurretConstants.RIGHT_S, TurretConstants.RIGHT_V);
        shooterLeft.setVeloCoefficients(TurretConstants.LEFT_P, TurretConstants.LEFT_I, TurretConstants.LEFT_D);
        shooterLeft.setFeedforwardCoefficients(TurretConstants.LEFT_S, TurretConstants.LEFT_V);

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
        return azimuthLeft.get();
    }

    public void shoot(int rpm) {
        double tps = (rpm * TurretConstants.TICKS_TO_REVOLUTION) / 60.0;
        shooterLeft.setVelocity(tps);
        shooterRight.setVelocity(-tps);
    }

    public double getShooterRPM() {
        return shooterRight.getVelocity() * 60.0 / TurretConstants.TICKS_TO_REVOLUTION;
    }
}