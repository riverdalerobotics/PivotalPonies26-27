package org.firstinspires.ftc.teamcode.Pathing;

import com.acmerobotics.dashboard.config.Config;

@Config
public class PIDController {
    public double kP, kI, kD;
    private double integral = 0.0;
    private double lastError = 0.0;
    private double maxIntegral = 1.0;
    private boolean firstRun = true;

    public PIDController(double kP, double kI, double kD) {
        this.kP = kP;
        this.kI = kI;
        this.kD = kD;
    }

    public void setGains(double kP, double kI, double kD) {
        this.kP = kP;
        this.kI = kI;
        this.kD = kD;
    }

    public double calculate(double error, double dt) {
        if (firstRun) {
            lastError = error;
            firstRun = false;
        }

        integral += error * dt;
        integral = Math.max(-maxIntegral, Math.min(maxIntegral, integral));

        double derivative = (error - lastError) / (dt > 0 ? dt : 0.02);
        lastError = error;

        return (kP * error) + (kI * integral) + (kD * derivative);
    }

    public void reset() {
        integral = 0.0;
        lastError = 0.0;
        firstRun = true;
    }

    public void setMaxIntegral(double maxIntegral) {
        this.maxIntegral = maxIntegral;
    }
}
