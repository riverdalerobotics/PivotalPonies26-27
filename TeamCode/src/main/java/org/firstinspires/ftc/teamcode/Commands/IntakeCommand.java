package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;

public class IntakeCommand extends CommandBase {

    Intake intake;
    Gamepad gamepad;

    public IntakeCommand(Intake i, Gamepad g) {
        intake = i;
        gamepad = g;

        addRequirements(intake);
    }

    @Override
    public void execute() {
        intake.setIntakeSpeed(-1);
    }

    @Override
    public void end(boolean wasInterrupted) {
        intake.setIntakeSpeed(0);
    }

}
