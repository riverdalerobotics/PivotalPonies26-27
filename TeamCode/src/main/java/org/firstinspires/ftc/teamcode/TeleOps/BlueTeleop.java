package org.firstinspires.ftc.teamcode.TeleOps;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Commands.DefaultDrive;
import org.firstinspires.ftc.teamcode.Commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.Commands.PointToTarget;
import org.firstinspires.ftc.teamcode.Commands.ShootCommand;
import org.firstinspires.ftc.teamcode.Commands.TransferCommand;
import org.firstinspires.ftc.teamcode.Commands.TurnTurretCommand;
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
    IntakeCommand intakeCommand;
    Turret turret;
    ShootCommand shootCommand;
    Transfer transfer;
    TransferCommand transferCommand;
    GamepadEx driveGamepad;

    @Override
    public void initialize() {
        intake = new Intake(hardwareMap);
        transfer =  new Transfer(hardwareMap);
        driveGamepad = new GamepadEx(gamepad1);
        matchInfo = new MatchInfo("blue");
        turret = new Turret(hardwareMap);
        chassis = new Chassis(hardwareMap);

        chassis.setDefaultCommand(new DefaultDrive(chassis, gamepad1));

        Button intakeTrigger = driveGamepad.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER);
        intakeCommand = new IntakeCommand(intake, gamepad1);
        intakeTrigger.whileHeld(intakeCommand);

        Button transferTrigger = driveGamepad.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER);
        transferCommand = new TransferCommand(transfer, gamepad1);
        transferTrigger.whileHeld(transferCommand);

        Button shootTrigger = driveGamepad.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER);
        shootCommand = new ShootCommand(turret, gamepad1, -5000);
        shootTrigger.whileHeld(shootCommand);

        Button alignTrigger = driveGamepad.getGamepadButton(GamepadKeys.Button.Y);
        alignTrigger.whileHeld(new PointToTarget(chassis, turret, telemetry));

        Button turretTrigger0 = driveGamepad.getGamepadButton(GamepadKeys.Button.A);
        turretTrigger0.whileActiveOnce(new TurnTurretCommand(turret, gamepad1, 85));

        Button turretTrigger90 = driveGamepad.getGamepadButton(GamepadKeys.Button.B);
        turretTrigger90.whileActiveOnce(new TurnTurretCommand(turret, gamepad1, 265));
    }

    @Override
    public void preRun() {
        matchInfo.startTimer();
    }

    @Override
    public void run() {
        super.run();
        telemetry.addData("Time", matchInfo.getTimeElapsed());
        telemetry.addData("Shooter RPM", turret.getShooterRPM());
        telemetry.addData("Shooter Azimuth", turret.getAzimuthPosition());
        telemetry.update();

        if (gamepad1.xWasPressed()) {
            chassis.reset_gyro();
        }
    }
}
