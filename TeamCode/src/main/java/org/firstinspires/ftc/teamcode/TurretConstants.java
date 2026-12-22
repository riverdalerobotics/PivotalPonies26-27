package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;

@Config
public class TurretConstants {
    public static double AZIMUTH_GEAR_RATIO = 98.07692 / 21.15383;
    public static double LEFT_P = 0.1;
    public static double LEFT_I = 0.001;
    public static double LEFT_D = 0;
    public static double LEFT_S = 0.0;
    public static double LEFT_V = 1.0;

    public static double k_P = 0.02;
    public static double k_I = 0;
    public static double k_D = 0.014;
    public static double RIGHT_S = 0.0;
    public static double RIGHT_V = 1.0;

    public static int TICKS_TO_REVOLUTION = 28;

    public static int SHOOTER_RPM = -3000;

    public static double FRONT_AIM = 264;
    public static double BACK_AIM = 82;
}
