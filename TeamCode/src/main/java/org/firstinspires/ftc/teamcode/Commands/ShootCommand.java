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
    boolean timerRunning = false, rumbled;
    int rpm;

    public ShootCommand(Turret t, Gamepad g, int rpm) {
        turret = t;
        turret.initPID();
        gamepad = g;
        this.rpm = rpm;

        addRequirements(turret);
    }

    @Override
    public void initialize() {
        rumbled = false;
    }

    @Override
    public void execute() {
        turret.shootPID(rpm);
        if (Math.abs(-turret.getShooterRPM() - rpm) < 30 && !rumbled) {
            // Give haptic feedback
            gamepad.rumble(500);
            rumbled = true;
        }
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
        turret.shootPID(0);
    }

}
