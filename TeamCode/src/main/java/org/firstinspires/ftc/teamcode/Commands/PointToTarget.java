package org.firstinspires.ftc.teamcode.Commands;

import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Subsystems.Chassis;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;

public class PointToTarget extends CommandBase {

    Chassis m_chassis;
    Turret m_turret;
    Telemetry m_telemetry;

    public PointToTarget(Chassis chassis, Turret turret, Telemetry t) {
        m_chassis = chassis;
        m_turret = turret;
        m_telemetry = t;

        addRequirements(turret); // Chassis is just required for localization
    }

    @Override
    public void initialize() {

    }

    @Override
    public void execute() {
        double orientation = ((Chassis.get_yaw() % 360) + 360) % 360;
        double goalAngle = 174;

        double lowerLimit = 82, upperLimit = 265;
        goalAngle = goalAngle - orientation;
        while (goalAngle < 0) {
            goalAngle += 360;
        }
        while (goalAngle > 361) {
            goalAngle -= 360;
        }

        // This value gets clamped to the limits
        m_turret.setAzimuthPosition(Math.max(lowerLimit, Math.min(goalAngle, upperLimit)));
        m_telemetry.addData("Turret Goal:", goalAngle);
        m_telemetry.addData("Robot Orientation:", orientation);
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {

    }
}
