package org.firstinspires.ftc.teamcode.TeleOps;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Commands.DefaultDrive;
import org.firstinspires.ftc.teamcode.Commands.IntakeCommand;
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
    Turret turret;
    ShootCommand shootCommand;
    Transfer transfer;
    TransferCommand transferCommand;
    GamepadEx driveGamepad;
    int currentShooterRpm;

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
        intakeTrigger.whileHeld(intakeCommand);

        Button spitTrigger = driveGamepad.getGamepadButton(GamepadKeys.Button.Y);
        spitCommand = new IntakeCommand(intake,transfer, turret, -0.2);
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
            currentShooterRpm -= 50;
            shootCommand.setRpm(currentShooterRpm);
        }
        if (gamepad1.dpadDownWasPressed()) {
            currentShooterRpm += 50;
            shootCommand.setRpm(currentShooterRpm);
        }

//        if (gamepad1.left_trigger > 0.1) {
//            intake.lowerFlowerEmptier();
//        } else {
//            intake.raiseFlowerEmptier();
//        }

        telemetry.put("Time", matchInfo.getTimeElapsed());
        telemetry.put("Shooter RPM", turret.getShooterRPM());
        telemetry.put("Target Shooter RPM", Math.abs(currentShooterRpm));
        telemetry.put("Shooter Mode", turret.turretMode);
        FtcDashboard.getInstance().sendTelemetryPacket(telemetry);

        if (gamepad1.aWasPressed()) {
            turret.changeTarget();
        }

        if (gamepad1.xWasPressed()) {
            chassis.reset_gyro();
        }

    }
}
