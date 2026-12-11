package org.firstinspires.ftc.teamcode.Autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Subsystems.Chassis;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;

@Autonomous(name = "Just Drive")
public class JustDriveAuto extends LinearOpMode {
    Chassis chassis;
    Turret turret;
    Intake intake;
    Transfer transfer;

    @Override
    public void runOpMode() throws InterruptedException {
        chassis = new Chassis(hardwareMap);
        turret = new Turret(hardwareMap);
        intake = new Intake(hardwareMap);
        transfer = new Transfer(hardwareMap);

        waitForStart();

        turret.shoot(-4000);
        waitMs(1500);

        transfer.setTransferSpeed(1);
        waitMs(7000);

        transfer.setTransferSpeed(0);
        turret.shoot(0);

        chassis.driveRobotCentric(0, 0.3, 0);
        waitMs(10000);

        chassis.driveRobotCentric(0, 0, 0);
    }

    private void waitMs(long durationMs) {
        long targetTime = System.currentTimeMillis() + durationMs;
        while (opModeIsActive() && System.currentTimeMillis() < targetTime) {
            idle();
        }
    }
}
