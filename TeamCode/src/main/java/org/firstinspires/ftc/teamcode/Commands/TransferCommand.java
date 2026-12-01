package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;

public class TransferCommand extends CommandBase {

    Transfer transfer;
    Gamepad gamepad;

    public TransferCommand(Transfer t, Gamepad g) {
        transfer = t;
        gamepad = g;

        addRequirements(transfer);
    }

    @Override
    public void execute() {
        transfer.setTransferSpeed(1);
    }

    @Override
    public void end(boolean wasInterrupted) {
        transfer.setTransferSpeed(0);
    }

}
