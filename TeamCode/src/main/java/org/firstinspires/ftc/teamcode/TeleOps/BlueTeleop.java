package org.firstinspires.ftc.teamcode.TeleOps;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Commands.IntakeCommand;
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

        Button intakeTrigger = driveGamepad.getGamepadButton(GamepadKeys.Button.A);
        intakeCommand = new IntakeCommand(intake, gamepad1);
        intakeTrigger.whileHeld(intakeCommand);

        Button transferTrigger = driveGamepad.getGamepadButton(GamepadKeys.Button.B);
        transferCommand = new TransferCommand(transfer, gamepad1);
        transferTrigger.whileHeld(transferCommand);

        Button turretTrigger0 = driveGamepad.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER);
        turretTrigger0.whileActiveOnce(new TurnTurretCommand(turret, gamepad1, 0));

        Button turretTrigger90 = driveGamepad.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER);
        turretTrigger90.whileActiveOnce(new TurnTurretCommand(turret, gamepad1, 360));
    }

    @Override
    public void preRun() {
        matchInfo.startTimer();
    }
}
