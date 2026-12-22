package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;

@Config
public class Constants {

    @Config
    public static class IntakeConstants {
        public static double FLOWER_EMPTIER_DOWN = 550.0;
        public static double FLOWER_EMPTIER_UP = 20.0;
        public static double INTAKE_SPEED = 1.0;

        public static double RPM_PER_SECOND = 200;
        public static double MAX_RPM_INCREASE = 500;
    }

    @Config
    public static class ChassisConstants {

    }

    @Config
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
