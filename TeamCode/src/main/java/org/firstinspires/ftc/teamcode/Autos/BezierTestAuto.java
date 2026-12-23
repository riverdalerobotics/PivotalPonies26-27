package org.firstinspires.ftc.teamcode.Autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Pathing.Path;
import org.firstinspires.ftc.teamcode.Pathing.Pose;
import org.firstinspires.ftc.teamcode.Pathing.QuadraticBezierCurve;
import org.firstinspires.ftc.teamcode.Subsystems.Chassis;
import org.firstinspires.ftc.teamcode.Subsystems.DeadwheelTracker;

@Autonomous(name = "Bezier Test Auto", group = "Autonomous")
public class BezierTestAuto extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
        Chassis chassis = new Chassis(hardwareMap);
        DeadwheelTracker tracker = new DeadwheelTracker(hardwareMap, "parallel", "transfer");

        // Initialize starting pose at (0, 0, 0 deg)
        tracker.setPosition(0.0, 0.0);

        // Define a Quadratic Bezier curve that stays strictly within a 36-inch bounding box (Max X: 24, Max Y: ~12)
        Pose startPose = new Pose(0.0, 0.0, 0.0);
        double controlX = 12.0;
        double controlY = 24.0;
        Pose endPose = new Pose(24.0, 0.0, 0.0);

        // Generate path with 50 sample waypoints along the curve
        Path bezierPath = new QuadraticBezierCurve(startPose, controlX, controlY, endPose).generatePath(50);

        waitForStart();

        bezierPath.reset();

        while (opModeIsActive() && !bezierPath.isFinished()) {
            Pose target = bezierPath.getCurrentWaypoint();
            
            // Drive along curve at max speed 0.3, with 1.0 inch position tolerance and 3.0 degree heading tolerance
            boolean reachedWaypoint = tracker.driveToPose(chassis, target, 0.3, 1.0, 3.0);

            if (reachedWaypoint) {
                bezierPath.advanceWaypoint();
            }

            tracker.addTelemetry(telemetry);
            telemetry.addData("Target X", target.getX());
            telemetry.addData("Target Y", target.getY());
            telemetry.addData("Target Heading", target.getHeading());
            telemetry.update();
        }

        // Stop robot
        chassis.driveRobotCentric(0, 0, 0);

        // Hold position and display telemetry
        while (opModeIsActive()) {
            tracker.updatePosition();
            tracker.addTelemetry(telemetry);
            telemetry.update();
        }
    }
}
