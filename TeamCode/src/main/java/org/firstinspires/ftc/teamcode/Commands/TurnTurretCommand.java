package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;

public class TurnTurretCommand extends CommandBase {

    Turret turret;
    Gamepad gamepad;
    double goalAngle;

    public TurnTurretCommand(Turret t, Gamepad g, double angle) {
        turret = t;
        gamepad = g;
        goalAngle = angle;
    }

    @Override
    public void execute() {
        turret.setAzimuthPosition(goalAngle);
    }

}
