package org.firstinspires.ftc.teamcode.Commands;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.Chassis;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;

public class PointToTarget extends CommandBase {

    Chassis m_chassis;
    Turret m_turret;
    TelemetryPacket m_telemetry;

    public PointToTarget(Chassis chassis, Turret turret, TelemetryPacket t) {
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
        m_telemetry.put("Turret Goal:", goalAngle);
        m_telemetry.put("Robot Orientation:", orientation);
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {

    }
}
