package org.firstinspires.ftc.teamcode.TeleOps;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Commands.DefaultDrive;
import org.firstinspires.ftc.teamcode.Commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.Commands.IntakeCommandStartSlow;
import org.firstinspires.ftc.teamcode.Commands.ShootCommand;
import org.firstinspires.ftc.teamcode.Commands.TransferCommand;
import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.MatchInfo;
import org.firstinspires.ftc.teamcode.Subsystems.Chassis;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;

@TeleOp(name = "Blue Teleop")
public class BlueTeleop extends CommandOpMode {
    Chassis chassis;
    MatchInfo matchInfo;
    Intake intake;
    IntakeCommand intakeCommand, spitCommand;
    IntakeCommandStartSlow intakeSS;
    Turret turret;
    ShootCommand shootCommand;
    Transfer transfer;
    TransferCommand transferCommand;
    GamepadEx driveGamepad;
    int currentShooterRpm;
    boolean flowerEmptierLowered = false;

    TelemetryPacket telemetry;

    @Override
    public void initialize() {
        intake = new Intake(hardwareMap);
        transfer =  new Transfer(hardwareMap);
        driveGamepad = new GamepadEx(gamepad1);
        matchInfo = new MatchInfo("blue");
        turret = new Turret(hardwareMap);
        chassis = new Chassis(hardwareMap);
        currentShooterRpm = Constants.TurretConstants.SHOOTER_RPM;

        telemetry = new TelemetryPacket();

        chassis.setDefaultCommand(new DefaultDrive(chassis, gamepad1));

        Button intakeTrigger = driveGamepad.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER);
        intakeCommand = new IntakeCommand(intake, transfer, turret, 1.0);
        intakeSS = new IntakeCommandStartSlow(intake, transfer, turret, 1.0);
        Trigger isShooting = new Trigger(turret::isShooting);

        isShooting.negate().and(intakeTrigger).whileActiveOnce(intakeCommand);
        isShooting.and(intakeTrigger).whileActiveOnce(intakeSS);

        Button spitTrigger = driveGamepad.getGamepadButton(GamepadKeys.Button.Y);
        spitCommand = new IntakeCommand(intake,transfer, turret, -0.4);
        spitTrigger.whileHeld(spitCommand);

        Button shootTrigger = driveGamepad.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER);
        shootCommand = new ShootCommand(turret, gamepad1, Constants.TurretConstants.SHOOTER_RPM);
        shootTrigger.whileHeld(shootCommand);
    }

    @Override
    public void preRun() {
        matchInfo.startTimer();
    }

    @Override
    public void run() {
        super.run();

        turret.autoAim(telemetry);

        if (gamepad1.dpadUpWasPressed()) {
            currentShooterRpm -= 30;
            shootCommand.setRpm(currentShooterRpm);
        }
        if (gamepad1.dpadDownWasPressed()) {
            currentShooterRpm += 30;
            shootCommand.setRpm(currentShooterRpm);
        }

        if (gamepad1.bWasPressed()) {
            flowerEmptierLowered = !flowerEmptierLowered;
        }

        if (gamepad1.left_trigger > 0.1) {
            intake.changeFlowerManual(2);
        }
        if (gamepad1.right_trigger >= 0.1) {
            intake.changeFlowerManual(-2);
        }

        if (flowerEmptierLowered) {
            intake.lowerFlowerEmptier();
        } else {
            intake.raiseFlowerEmptier();
        }

        if (gamepad2.dpadLeftWasPressed()) {
            turret.adjustTarget(-1);
        }
        if (gamepad2.dpadRightWasPressed()) {
            turret.adjustTarget(1);
        }

        // Live PID tuning via Gamepad 2
        if (gamepad2.dpadUpWasPressed()) {
            Constants.TurretConstants.k_P += 0.01;
        }
        if (gamepad2.dpadDownWasPressed()) {
            Constants.TurretConstants.k_P = Math.max(0, Constants.TurretConstants.k_P - 0.01);
        }
        if (gamepad2.xWasPressed()) {
            Constants.TurretConstants.k_I += 0.0001;
        }
        if (gamepad2.yWasPressed()) {
            Constants.TurretConstants.k_I = Math.max(0, Constants.TurretConstants.k_I - 0.0001);
        }
        if (gamepad2.aWasPressed()) {
            Constants.TurretConstants.k_D += 0.001;
        }
        if (gamepad2.bWasPressed()) {
            Constants.TurretConstants.k_D = Math.max(0, Constants.TurretConstants.k_D - 0.001);
        }

        telemetry.put("Time", matchInfo.getTimeElapsed());
        telemetry.put("Shooter RPM", turret.getShooterRPM());
        telemetry.put("Filtered RPM", turret.getFilteredShooterRPM());
        telemetry.put("Shooter Power", turret.getShooterPower());
        telemetry.put("PID P", Constants.TurretConstants.k_P);
        telemetry.put("PID I", Constants.TurretConstants.k_I);
        telemetry.put("PID D", Constants.TurretConstants.k_D);
        telemetry.put("Target Shooter RPM", Math.abs(currentShooterRpm));
        FtcDashboard.getInstance().sendTelemetryPacket(telemetry);

        if (gamepad1.aWasPressed()) {
            turret.changeTarget();
        }

        if (gamepad1.xWasPressed()) {
            chassis.reset_gyro();
        }

    }
}
