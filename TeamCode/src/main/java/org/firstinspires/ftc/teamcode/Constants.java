package org.firstinspires.ftc.teamcode;


public class Constants {

    public static class IntakeConstants {
        public static double FLOWER_EMPTIER_DOWN = 0.5;
        public static double FLOWER_EMPTIER_UP = 0.0;
        public static double INTAKE_SPEED = 1.0;
    }

    public static class TurretConstants {
        public static double AZIMUTH_GEAR_RATIO = 98.07692/21.15383;
        public static double LEFT_P = 0.1;
        public static double LEFT_I = 0;
        public static double LEFT_D = 0;
        public static double LEFT_S = 0.0;
        public static double LEFT_V = 1.0;

        public static double RIGHT_P = 0.1;
        public static double RIGHT_I = 0;
        public static double RIGHT_D = 0;
        public static double RIGHT_S = 0.0;
        public static double RIGHT_V = 1.0;

        public static int TICKS_TO_REVOLUTION = 28;
    }

    public static class ChassisConstants {

    }

    public static class VisionConstants {
        public static int[] red = {0, 255, 0, 0};
        public static int[] blue = {0, 0, 0, 255};
        public static int[] yellow = {0, 255, 255, 0};

        public static int[] redHiveLeft = {0, 0, 0}; // TODO: Find values for these numbers
        public static int[] redHiveRight = {0, 0, 0};
        public static int[] blueHiveLeft = {0, 0, 0};
        public static int[] blueHiveRight = {0, 0, 0};

    }
}
