//package org.firstinspires.ftc.teamcode.Subsystems;
//
//import com.seattlesolvers.solverslib.hardware.SensorColor;
//import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
//
//public class Transfer {
//    private SensorColor colorSensor;
//    private MotorEx motor;
//
//    public Transfer(SensorColor colorSensor, MotorEx motor) {
//        this.colorSensor = colorSensor;
//        this.motor = motor;
//    }
//
//    public double getColorDist(int[] color1, int[] color2) {
//        double dist = 0;
//        for (int i = 0; i < color1.length; i++) {
//            dist += Math.pow(color1[i] - color2[i], 2);
//        }
//        return dist;
//    }
//
//    public void getCurrentColor() {
//        int[] colors = colorSensor.getARGB();
//    }
//}

package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;
import org.firstinspires.ftc.teamcode.Constants.IntakeConstants;

public class Transfer extends SubsystemBase {
    //    private final ServoEx flowerLeft, flowerRight;
    private final MotorEx transfer;

    public Transfer(HardwareMap hardwareMap) {
//        flowerLeft = new ServoEx(hardwareMap, "flowerLeft", 300);
//        flowerRight = new ServoEx(hardwareMap, "flowerRight", 300);
//        flowerRight.setInverted(true);
        transfer = new MotorEx(hardwareMap, "transfer");
    }

    public void setTransferSpeed(double speed) { transfer.set(speed); }

    public void spit() { setTransferSpeed(-1); }

//    public void lowerFlowerEmptier() {
//        flowerLeft.set(IntakeConstants.FLOWER_EMPTIER_DOWN);
//        flowerRight.set(IntakeConstants.FLOWER_EMPTIER_DOWN);
//    }
//
//    public void raiseFlowerEmptier() {
//        flowerLeft.set(IntakeConstants.FLOWER_EMPTIER_UP);
//        flowerRight.set(IntakeConstants.FLOWER_EMPTIER_UP);
//    }
}
