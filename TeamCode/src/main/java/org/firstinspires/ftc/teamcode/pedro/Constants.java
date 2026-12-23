package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.Encoder;
import com.pedropathing.revhub.localizers.RevHubIMU;
import com.pedropathing.revhub.localizers.TwoWheelConfig;
import com.pedropathing.revhub.localizers.TwoWheelLocalizer;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Constants {

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("frontLeft");
        c.frontRightName.set("frontRight");
        c.backLeftName.set("backLeft");
        c.backRightName.set("backRight");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    public static TwoWheelConfig localizerConfig = new TwoWheelConfig(c -> {
        c.xPodName.set("parallel");
        c.yPodName.set("transfer");
        c.imuName.set("imu");
        c.xPodOffset.set(-10.171849050951401);
        c.yPodOffset.set(8.964618401228112);
        c.forwardTicksToInches.set(0.002802961786901745);
        c.strafeTicksToInches.set(0.0029489914754518057);
        c.xPodDirection.set(Encoder.FORWARD);
        c.yPodDirection.set(Encoder.FORWARD);
        c.imu.set(new RevHubIMU(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.BACKWARD
        )));
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.25140430208517806);
                Controller secondaryTranslationalForward = Controller.proportional(0.09288717197380092);
                Controller primaryTranslationalLateral = Controller.proportional(0.4966758544257736);
                Controller secondaryTranslationalLateral = Controller.proportional(0.18350845678706978);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.011169338871280158));
                c.brake.set(Controller.proportionalFeedforward(0.009493938040588134));

                c.headingFeedback.set(Controller.proportional(10.912830988030052));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.08075218971587281, -0.0040270772075616575));

                c.linearBrakeCoefficients.set(Matrix.diag(1.8613314717322957, 1.4847619645364558));
                c.quadraticBrakeCoefficients.set(Matrix.diag(-0.02403593738911216, -0.016076721707057144));

                c.maxAchievableForwardVelocity.set(86.41839980981914);
                c.maxAchievableStrafeVelocity.set(81.15102688169236);
                c.naturalForwardDeceleration.set(54.06063475197687);
                c.naturalStrafeDeceleration.set(51.17160630482148);
            }
    );

    public static Follower create(HardwareMap h) {
        return new Follower(
                new TwoWheelLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}
