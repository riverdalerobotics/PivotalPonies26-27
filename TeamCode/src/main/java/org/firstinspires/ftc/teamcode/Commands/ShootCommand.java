package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.Turret;

public class ShootCommand extends CommandBase {

    Turret turret;
    Gamepad gamepad;
    int rpm;

    public ShootCommand(Turret t, Gamepad g, int rpm) {
        turret = t;
        gamepad = g;
        this.rpm = rpm;

        addRequirements(turret);
    }

    @Override
    public void execute() {
        turret.shoot(rpm);
    }

    @Override
    public void end(boolean wasInterrupted) {
        turret.shoot(0);
    }

}
