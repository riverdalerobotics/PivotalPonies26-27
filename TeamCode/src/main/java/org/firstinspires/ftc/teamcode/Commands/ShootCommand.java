package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.util.Timing;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;


public class ShootCommand extends CommandBase {

    Turret turret;
    Gamepad gamepad;
    long startTime = 0;
    boolean timerRunning = false;
    int rpm;

    public ShootCommand(Turret t, Gamepad g, int rpm) {
        turret = t;
        gamepad = g;
        this.rpm = rpm;

        addRequirements(turret);
    }

    @Override
    public void execute() {
        if (turret.turretMode.equals("rest")) {
            timerRunning = false;
            turret.turretMode = "rev";
        }
        if (turret.turretMode.equals("shoot") && !timerRunning) {
            timerRunning = true;
            startTime = System.currentTimeMillis();
        }

        long final_rpm = rpm;

        if (timerRunning) {
            double elapsedSeconds = (System.currentTimeMillis() - startTime) / 1000.0;
            long increase = (long) (elapsedSeconds * Constants.IntakeConstants.RPM_PER_SECOND);
            increase = Math.min(increase, (long) Constants.IntakeConstants.MAX_RPM_INCREASE);
            if (rpm < 0) {
                final_rpm -= increase;
            } else {
                final_rpm += increase;
            }
        }

        turret.shoot((int) final_rpm);
    }

    public void setRpm(int rpm) {
        this.rpm = rpm;
    }

    public int getRpm() {
        return rpm;
    }

    @Override
    public void end(boolean wasInterrupted) {
        timerRunning = false;
        turret.shoot(0);
    }

}
