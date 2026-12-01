package org.firstinspires.ftc.teamcode;

public class Constants {
    public static class IntakeConstants {
        public static final double FLOWER_EMPTIER_DOWN = 0.5;
        public static final double FLOWER_EMPTIER_UP = 0.0;
        public static final double INTAKE_SPEED = 1.0;
    }

    public static class TurretConstants {
        public static final double AZIMUTH_GEAR_RATIO = 98.07692/21.15383;
        public static final double LEFT_P = 0.1;
        public static final double LEFT_I = 0;
        public static final double LEFT_D = 0;

        public static final double RIGHT_P = 0.1;
        public static final double RIGHT_I = 0;
        public static final double RIGHT_D = 0;

        public static final int TICKS_TO_REVOLUTION = 28;
    }

    public static class ChassisConstants {

    }

    public static class VisionConstants {
        public static final int[] red = {0, 255, 0, 0};
        public static final int[] blue = {0, 0, 0, 255};
        public static final int[] yellow = {0, 255, 255, 0};

        public static final int[] redHiveLeft = {0, 0, 0}; // TODO: Find values for these numbers
        public static final int[] redHiveRight = {0, 0, 0};
        public static final int[] blueHiveLeft = {0, 0, 0};
        public static final int[] blueHiveRight = {0, 0, 0};

    }
}
