package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;

public class IntakeCommand extends CommandBase {

    Intake intake;
    Gamepad gamepad;
    Transfer transfer;

    public IntakeCommand(Intake i, Transfer t, Gamepad g) {
        intake = i;
        transfer = t;
        gamepad = g;

        addRequirements(intake);
        addRequirements(transfer);
    }

    @Override
    public void execute() {
        intake.setIntakeSpeed(-1);
        transfer.setTransferSpeed(1);
    }

    @Override
    public void end(boolean wasInterrupted) {
        intake.setIntakeSpeed(0);
        transfer.setTransferSpeed(0);
    }

}
