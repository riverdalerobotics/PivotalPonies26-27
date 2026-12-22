package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;

public class IntakeCommandStartSlow extends CommandBase {

    Intake intake;
    Transfer transfer;
    Turret turret;
    double power;
    long startTime;

    public IntakeCommandStartSlow(Intake i, Transfer t, Turret t_2, double p) {
        intake = i;
        transfer = t;
        power = p;
        turret = t_2;

        addRequirements(intake);
        addRequirements(transfer);
    }

    @Override
    public void initialize() {
        startTime = System.currentTimeMillis();
    }

    @Override
    public void execute() {
        if (turret.turretMode.equals("rev") && power == 1.0) {
            turret.turretMode = "shoot";
        }
        if (System.currentTimeMillis() - startTime < 500) {
            intake.setIntakeSpeed(Math.min(-power/2, -0.4));
            transfer.setTransferSpeed(Math.max(power/2, 0.4));
        } else {
            intake.setIntakeSpeed(-power);
            transfer.setTransferSpeed(power);
        }
    }

    @Override
    public void end(boolean wasInterrupted) {
        turret.turretMode = "rest";
        intake.setIntakeSpeed(0);
        transfer.setTransferSpeed(0);
    }

}
