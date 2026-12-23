package org.firstinspires.ftc.teamcode.Subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Pathing.Pose;
import org.firstinspires.ftc.teamcode.Pathing.PIDController;
import org.firstinspires.ftc.teamcode.Pathing.Path;

@Config
public class DeadwheelTracker {
    private final DcMotorEx parallelEncoder;
    private final DcMotorEx perpEncoder;
    
    private int lastParallelTicks = 0;
    private int lastPerpTicks = 0;
    
    private double posX = 0.0; // X position in inches (Strafe)
    private double posY = 0.0; // Y position in inches (Forward)
    
    private double headingOffset = 0.0;

    // Configurable constants for ticks per inch, wheel offsets, and encoder directions (tunable in FTC Dashboard)
    public static double TICKS_PER_INCH = 505.3;
    public static double PARALLEL_X_OFFSET = 5.306; // inches (Right of center)
    public static double PERP_Y_OFFSET = -3.208;    // inches (Behind center of rotation)
    public static boolean REVERSE_PARALLEL = false;
    public static boolean REVERSE_PERP = false;

    private double lastHeadingDegrees = 0.0;

    public DeadwheelTracker(HardwareMap hardwareMap, String parallelEncoderName, String perpEncoderName) {
        parallelEncoder = hardwareMap.get(DcMotorEx.class, parallelEncoderName);
        perpEncoder = hardwareMap.get(DcMotorEx.class, perpEncoderName);
        
        lastParallelTicks = parallelEncoder.getCurrentPosition();
        lastPerpTicks = perpEncoder.getCurrentPosition();
        lastHeadingDegrees = getHeading();
    }

    public double getHeading() {
        return Chassis.get_yaw() + headingOffset;
    }

    public void updatePosition() {
        int currentParallelTicks = parallelEncoder.getCurrentPosition();
        int currentPerpTicks = perpEncoder.getCurrentPosition();
        
        int deltaParallel = (currentParallelTicks - lastParallelTicks) * (REVERSE_PARALLEL ? -1 : 1);
        int deltaPerp = (currentPerpTicks - lastPerpTicks) * (REVERSE_PERP ? -1 : 1);
        
        lastParallelTicks = currentParallelTicks;
        lastPerpTicks = currentPerpTicks;

        double currentHeadingDegrees = getHeading();
        double deltaHeadingDegrees = currentHeadingDegrees - lastHeadingDegrees;
        lastHeadingDegrees = currentHeadingDegrees;
        double deltaHeadingRadians = Math.toRadians(deltaHeadingDegrees);
        
        double inchesPerTick = 1.0 / TICKS_PER_INCH;
        
        // Compensate for deadwheel offsets during turning arcs
        double deltaParallelInches = (deltaParallel * inchesPerTick) - (PARALLEL_X_OFFSET * deltaHeadingRadians);
        double deltaPerpInches = (deltaPerp * inchesPerTick) + (PERP_Y_OFFSET * deltaHeadingRadians);
        
        double headingRadians = Math.toRadians(currentHeadingDegrees);
        double sin = Math.sin(headingRadians);
        double cos = Math.cos(headingRadians);
        
        // Original Working Coordinate System: X = Strafe, Y = Forward
        double deltaX = deltaPerpInches * cos - deltaParallelInches * sin;
        double deltaY = deltaPerpInches * sin + deltaParallelInches * cos;
        
        posX += deltaX;
        posY += deltaY;
    }

    public double getX() {
        return posX;
    }

    public double getY() {
        return posY;
    }

    public void resetPosition() {
        setPosition(0.0, 0.0, 0.0);
    }

    public void setPosition(Pose startPose) {
        posX = startPose.getX();
        posY = startPose.getY();
        headingOffset = startPose.getHeading() - Chassis.get_yaw();
        lastParallelTicks = parallelEncoder.getCurrentPosition();
        lastPerpTicks = perpEncoder.getCurrentPosition();
        lastHeadingDegrees = getHeading();
    }

    public void setPosition(double startX, double startY) {
        setPosition(startX, startY, 0.0);
    }

    public void setPosition(double startX, double startY, double startHeading) {
        setPosition(new Pose(startX, startY, startHeading));
    }

    public Pose getPose() {
        return new Pose(posX, posY, getHeading());
    }

    // Translation PID constants and controller
    public static double TRANSL_P = 0.1;
    public static double TRANSL_I = 0.0;
    public static double TRANSL_D = 0.0;
    private final PIDController translationPid = new PIDController(TRANSL_P, TRANSL_I, TRANSL_D);

    // Heading PID constants and controller
    public static double HEADING_P = 0.035;
    public static double HEADING_I = 0.00001;
    public static double HEADING_D = 0.001;
    private final PIDController headingPid = new PIDController(HEADING_P, HEADING_I, HEADING_D);

    public static double MAX_TURN_SPEED = 0.6;
    private final ElapsedTime loopTimer = new ElapsedTime();

    private Pose lastTargetPose = null;
    private Pose segmentStartPose = null;
    private double segmentTotalDistance = 0.0;

    public boolean driveToPoint(Chassis chassis, double targetX, double targetY, double maxSpeed, double toleranceInches) {
        return driveToPose(chassis, new Pose(targetX, targetY, getHeading()), maxSpeed, toleranceInches, 360.0);
    }

    public boolean followPath(Chassis chassis, Path path, double maxSpeed, double finalTolerance, double finalHeadingTolerance) {
        if (path.isFinished()) {
            chassis.driveRobotCentric(0, 0, 0);
            return true;
        }

        Pose target = path.getCurrentWaypoint();
        boolean isLast = path.isLastWaypoint();

        // Intermediate points use a generous look-ahead tolerance (3.0 inches) so the robot glides through them without stopping
        double tolerance = isLast ? finalTolerance : 3.0;
        double headingTolerance = isLast ? finalHeadingTolerance : 360.0;

        boolean reached = driveToPoseInternal(chassis, target, maxSpeed, tolerance, headingTolerance, isLast);

        if (reached) {
            if (!isLast) {
                path.advanceWaypoint();
            } else {
                return true;
            }
        }

        return false;
    }

    public boolean driveToPose(Chassis chassis, Pose targetPose, double maxSpeed, double translationTolerance, double headingToleranceDegrees) {
        return driveToPoseInternal(chassis, targetPose, maxSpeed, translationTolerance, headingToleranceDegrees, true);
    }

    private boolean driveToPoseInternal(Chassis chassis, Pose targetPose, double maxSpeed, double translationTolerance, double headingToleranceDegrees, boolean isFinalTarget) {
        updatePosition();
        double dt = loopTimer.seconds();
        loopTimer.reset();

        // Update PID gains dynamically (allows tuning in FTC Dashboard)
        translationPid.setGains(TRANSL_P, TRANSL_I, TRANSL_D);
        headingPid.setGains(HEADING_P, HEADING_I, HEADING_D);

        // Check if target pose changed (new waypoint/segment)
        if (lastTargetPose == null || lastTargetPose.getX() != targetPose.getX() || lastTargetPose.getY() != targetPose.getY() || lastTargetPose.getHeading() != targetPose.getHeading()) {
            lastTargetPose = targetPose;
            segmentStartPose = getPose();
            segmentTotalDistance = segmentStartPose.distanceTo(targetPose);
            translationPid.reset();
            headingPid.reset();
        }

        double currentHeading = getHeading();
        double errorX = targetPose.getX() - posX;
        double errorY = targetPose.getY() - posY;
        double distance = Math.hypot(errorX, errorY);

        // Calculate smooth interpolated target heading based on distance progress along path segment
        double startHeading = segmentStartPose != null ? segmentStartPose.getHeading() : currentHeading;
        double finalHeading = targetPose.getHeading();

        double progress = 0.0;
        if (segmentTotalDistance > 0.01) {
            progress = 1.0 - (distance / segmentTotalDistance);
            progress = Math.max(0.0, Math.min(1.0, progress));
        } else {
            progress = 1.0;
        }

        double headingDiff = finalHeading - startHeading;
        while (headingDiff > 180) headingDiff -= 360;
        while (headingDiff < -180) headingDiff += 360;

        double interpolatedTargetHeading = startHeading + progress * headingDiff;

        // Heading error calculation with angle wrapping (-180 to 180)
        double headingError = interpolatedTargetHeading - currentHeading;
        while (headingError > 180) headingError -= 360;
        while (headingError < -180) headingError += 360;

        boolean positionReached = distance < translationTolerance;
        
        // Final heading check against target final heading
        double finalHeadingError = finalHeading - currentHeading;
        while (finalHeadingError > 180) finalHeadingError -= 360;
        while (finalHeadingError < -180) finalHeadingError += 360;
        boolean headingReached = Math.abs(finalHeadingError) < headingToleranceDegrees;

        if (positionReached && (headingReached || !isFinalTarget)) {
            if (isFinalTarget) {
                chassis.driveRobotCentric(0, 0, 0);
                translationPid.reset();
                headingPid.reset();
            }
            return true;
        }

        // Translation control via PID
        double robotStrafe = 0.0;
        double robotForward = 0.0;
        double speed = 0.0;

        if (!positionReached) {
            double headingRad = Math.toRadians(currentHeading);
            double cos = Math.cos(headingRad);
            double sin = Math.sin(headingRad);

            // Convert field errors to robot-centric strafe and forward power vectors (inverted to match target direction)
            robotStrafe = -(errorX * cos + errorY * sin);
            robotForward = -(-errorX * sin + errorY * cos);

            // Normalize direction vector
            double mag = Math.hypot(robotStrafe, robotForward);
            if (mag > 0) {
                robotStrafe /= mag;
                robotForward /= mag;
            }

            // PID calculation for translation speed
            speed = translationPid.calculate(distance, dt);
            speed = Math.max(-maxSpeed, Math.min(maxSpeed, speed));

            // Only slow down on final approach if this is the final target
            if (isFinalTarget && distance < 4.0 && Math.abs(speed) < 0.15) {
                speed = Math.copySign(0.15, speed);
            }
        }

        // Heading control via PID
        double turnPower = headingPid.calculate(headingError, dt);
        turnPower = Math.max(-MAX_TURN_SPEED, Math.min(MAX_TURN_SPEED, turnPower));

        // Pass strafe, forward, and turn to chassis (negate turnPower to match chassis drive inversion)
        chassis.driveRobotCentric(-robotStrafe * speed, robotForward * speed, -turnPower);
        return false;
    }

    public void addTelemetry(Telemetry telemetry) {
        telemetry.addData("Odometry X (in)", posX);
        telemetry.addData("Odometry Y (in)", posY);
        telemetry.addData("Heading (deg)", getHeading());
    }
}
