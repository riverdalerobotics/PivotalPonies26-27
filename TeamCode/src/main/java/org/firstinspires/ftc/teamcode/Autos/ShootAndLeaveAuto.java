package org.firstinspires.ftc.teamcode.Autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.teamcode.Subsystems.Chassis;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;

@Autonomous(name = "ShootAndLeave")
public class ShootAndLeaveAuto extends LinearOpMode {
    Chassis chassis;
    Turret turret;
    Intake intake;
    Transfer transfer;
    VoltageSensor v;

    @Override
    public void runOpMode() throws InterruptedException {
        chassis = new Chassis(hardwareMap);
        turret = new Turret(hardwareMap);
        intake = new Intake(hardwareMap);
        transfer = new Transfer(hardwareMap);
        v = hardwareMap.get(VoltageSensor.class, "Control Hub");

        waitForStart();

        turret.shootPID(-3300 + (13.68 - v.getVoltage()) * 150);

        for (int i = 0; i < 6; i++) {
            transfer.setTransferSpeed(0);
            waitMs(1500);

            transfer.setTransferSpeed(0.2 + 0.15*i);
            waitMs(500);
        }

        turret.shootPID(0);
        waitMs(1500);

        chassis.driveRobotCentric(0, 0.3, 0);
        intake.setIntakeSpeed(-1);
        waitMs(5000);

        intake.setIntakeSpeed(0);
        chassis.driveRobotCentric(0, 0, 0);
    }

    private void waitMs(long durationMs) {
        long targetTime = System.currentTimeMillis() + durationMs;
        while (opModeIsActive() && System.currentTimeMillis() < targetTime) {
            idle();
        }
    }
}
