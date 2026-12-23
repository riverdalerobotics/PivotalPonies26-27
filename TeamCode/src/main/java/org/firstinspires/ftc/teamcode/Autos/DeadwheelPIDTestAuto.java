package org.firstinspires.ftc.teamcode.Autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Pathing.Path;
import org.firstinspires.ftc.teamcode.Pathing.Pose;
import org.firstinspires.ftc.teamcode.Subsystems.Chassis;
import org.firstinspires.ftc.teamcode.Subsystems.DeadwheelTracker;

@Autonomous(name = "Deadwheel PID Test Auto", group = "Autonomous")
public class DeadwheelPIDTestAuto extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
        Chassis chassis = new Chassis(hardwareMap);
        // Note: verify encoder port names ("parallel", "transfer") match your robot configuration
        DeadwheelTracker tracker = new DeadwheelTracker(hardwareMap, "parallel", "transfer");

        // Initialize starting pose (X = 0, Y = 0, Heading = 0 deg)
        tracker.setPosition(0.0, 0.0);

        // Build a simple test path using our new Path and Pose classes
        Path path = new Path()
                .add(new Pose(0.0, 24.0, 0.0))    // Drive forward 24 inches
                .add(new Pose(24.0, 24.0, 90.0))  // Strafe right 24 inches and turn to 90 degrees
                .add(new Pose(0.0, 0.0, 0.0));    // Return to start (0, 0, 0 deg)

        waitForStart();

        path.reset();

        while (opModeIsActive() && !path.isFinished()) {
            Pose target = path.getCurrentWaypoint();
            
            // Drive to current waypoint pose with max speed 0.3, 1.0 inch position tolerance, 2.0 degree heading tolerance
            boolean reachedWaypoint = tracker.driveToPose(chassis, target, 0.3, 1.0, 2.0);

            if (reachedWaypoint) {
                path.advanceWaypoint();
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
