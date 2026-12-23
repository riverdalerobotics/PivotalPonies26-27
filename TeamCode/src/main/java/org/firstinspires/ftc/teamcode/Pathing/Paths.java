package org.firstinspires.ftc.teamcode.Pathing;

public class Paths {

    // Define reusable poses (X forward, Y left, Heading in degrees)
    private final Pose start = new Pose(55.1089, 8.1782, 90.0);
    private final Pose path1End = new Pose(54.5743, 29.2280, 180.0);

    private final Pose path2Start = new Pose(54.5743, 29.2280, 180.0);
    private final Pose path2End = new Pose(29.4023, 8.0587, 180.0);

    private final Pose intakeRedFlowerStart = new Pose(29.4023, 8.0587, 180.0);
    private final Pose intakeRedFlowerEnd = new Pose(5.7880, 8.0600, 180.0);

    /**
     * Helper to create a straight line path between two poses (start and end).
     */
    private Path line(Pose startPose, Pose endPose) {
        Path path = new Path();
        path.add(startPose);
        path.add(endPose);
        return path;
    }

    /**
     * Helper to create a Quadratic Bezier curve path with 1 control point.
     */
    private Path curve(Pose startPose, double controlX, double controlY, Pose endPose, int samples) {
        return new QuadraticBezierCurve(startPose, controlX, controlY, endPose).generatePath(samples);
    }

    public Path path1() {
        return line(start, path1End);
    }

    public Path path2() {
        return line(path2Start, path2End);
    }

    public Path intakeRedFlower() {
        return line(intakeRedFlowerStart, intakeRedFlowerEnd);
    }
}
