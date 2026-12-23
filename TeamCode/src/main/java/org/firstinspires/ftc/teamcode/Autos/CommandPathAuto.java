package org.firstinspires.ftc.teamcode.Autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;

import org.firstinspires.ftc.teamcode.Commands.FollowPathCommand;
import org.firstinspires.ftc.teamcode.Commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.Pathing.Paths;
import org.firstinspires.ftc.teamcode.Subsystems.Chassis;
import org.firstinspires.ftc.teamcode.Subsystems.DeadwheelTracker;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;

@Autonomous(name = "Command Path Auto", group = "Autonomous")
public class CommandPathAuto extends CommandOpMode {

    Chassis chassis;
    DeadwheelTracker tracker;
    Intake intake;
    Transfer transfer;
    Turret turret;

    @Override
    public void initialize() {
        chassis = new Chassis(hardwareMap);
        tracker = new DeadwheelTracker(hardwareMap, "parallel", "transfer");
        intake = new Intake(hardwareMap);
        transfer = new Transfer(hardwareMap);
        turret = new Turret(hardwareMap);

        Paths paths = new Paths();

        // Set starting position to path1 start pose
        tracker.setPosition(55.1089, 8.1782, 90.0);

        // Define commands for paths
        FollowPathCommand followPath1 = new FollowPathCommand(chassis, tracker, paths.path1(), 0.3, 1.0, 3.0);
        FollowPathCommand followPath2 = new FollowPathCommand(chassis, tracker, paths.path2(), 0.3, 1.0, 3.0);
        FollowPathCommand followIntakePath = new FollowPathCommand(chassis, tracker, paths.intakeRedFlower(), 0.3, 1.0, 3.0);

        // Intake command running intake at full power (1.0)
        IntakeCommand intakeCommand = new IntakeCommand(intake, transfer, turret, 1.0);

        // Run intake in parallel while following the intake path
        ParallelCommandGroup intakeWhileDriving = new ParallelCommandGroup(
                followIntakePath,
                intakeCommand
        );

        // Sequential command group: path1 -> path2 -> (intake path + intake running)
        SequentialCommandGroup autoGroup = new SequentialCommandGroup(
                followPath1,
                followPath2,
                intakeWhileDriving
        );

        schedule(autoGroup);
    }
}
