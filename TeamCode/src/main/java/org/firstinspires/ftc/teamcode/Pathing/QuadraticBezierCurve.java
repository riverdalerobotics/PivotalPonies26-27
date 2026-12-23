package org.firstinspires.ftc.teamcode.Pathing;

public class QuadraticBezierCurve {
    private final Pose startPose;
    private final double controlX, controlY;
    private final Pose endPose;

    public QuadraticBezierCurve(Pose startPose, double controlX, double controlY, Pose endPose) {
        this.startPose = startPose;
        this.controlX = controlX;
        this.controlY = controlY;
        this.endPose = endPose;
    }

    /**
     * Evaluates the Quadratic Bezier curve at parameter t (0.0 to 1.0).
     */
    public Pose evaluate(double t) {
        double u = 1.0 - t;
        double uu = u * u;
        double tt = t * t;
        double ut = 2.0 * u * t;

        double x = uu * startPose.getX() + ut * controlX + tt * endPose.getX();
        double y = uu * startPose.getY() + ut * controlY + tt * endPose.getY();

        // Smoothly interpolate heading from start to end heading
        double startH = startPose.getHeading();
        double endH = endPose.getHeading();
        double headingDiff = endH - startH;
        while (headingDiff > 180) headingDiff -= 360;
        while (headingDiff < -180) headingDiff += 360;
        double heading = startH + t * headingDiff;

        return new Pose(x, y, heading);
    }

    /**
     * Discretizes the curve into a Path with N line-approximated waypoints.
     */
    public Path generatePath(int sampleCount) {
        Path path = new Path();
        for (int i = 0; i <= sampleCount; i++) {
            double t = (double) i / sampleCount;
            path.add(evaluate(t));
        }
        return path;
    }
}
