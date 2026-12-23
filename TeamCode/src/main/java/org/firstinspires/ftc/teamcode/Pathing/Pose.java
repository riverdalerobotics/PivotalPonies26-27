package org.firstinspires.ftc.teamcode.Pathing;

public class Pose {
    private double x;
    private double y;
    private double heading; // in degrees

    public Pose(double x, double y, double heading) {
        this.x = x;
        this.y = y;
        this.heading = heading;
    }

    public Pose(double x, double y) {
        this.x = x;
        this.y = y;
        this.heading = 0.0;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getHeading() {
        return heading;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setHeading(double heading) {
        this.heading = heading;
    }

    public double distanceTo(Pose other) {
        double dx = other.x - this.x;
        double dy = other.y - this.y;
        return Math.hypot(dx, dy);
    }

    public double angleTo(Pose other) {
        double dx = other.x - this.x;
        double dy = other.y - this.y;
        return Math.toDegrees(Math.atan2(dy, dx));
    }
}
