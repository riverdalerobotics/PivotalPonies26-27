package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.CommandBase;
import org.firstinspires.ftc.teamcode.Pathing.Path;
import org.firstinspires.ftc.teamcode.Subsystems.Chassis;
import org.firstinspires.ftc.teamcode.Subsystems.DeadwheelTracker;

public class FollowPathCommand extends CommandBase {
    private final Chassis chassis;
    private final DeadwheelTracker tracker;
    private final Path path;
    private final double maxSpeed;
    private final double finalTolerance;
    private final double finalHeadingTolerance;

    public FollowPathCommand(Chassis chassis, DeadwheelTracker tracker, Path path, double maxSpeed, double finalTolerance, double finalHeadingTolerance) {
        this.chassis = chassis;
        this.tracker = tracker;
        this.path = path;
        this.maxSpeed = maxSpeed;
        this.finalTolerance = finalTolerance;
        this.finalHeadingTolerance = finalHeadingTolerance;
        
        addRequirements(chassis);
    }

    @Override
    public void initialize() {
        path.reset();
    }

    @Override
    public void execute() {
        tracker.followPath(chassis, path, maxSpeed, finalTolerance, finalHeadingTolerance);
    }

    @Override
    public boolean isFinished() {
        return path.isFinished();
    }

    @Override
    public void end(boolean wasInterrupted) {
        chassis.driveRobotCentric(0, 0, 0);
    }
}
