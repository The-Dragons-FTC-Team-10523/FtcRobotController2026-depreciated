package org.firstinspires.ftc.teamcode.TeamCode.Auto;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.TeamCode.Subsystems.Cameras;
import org.firstinspires.ftc.teamcode.TeamCode.Subsystems.RobotClass;
import org.firstinspires.ftc.teamcode.TeamCode.Subsystems.Turret;
import org.firstinspires.ftc.teamcode.TeamCode.Subsystems.alliance;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;
//import com.pedropathing.follower.Follower;
//import org.firstinspires.ftc.teamcode.TeamCode.pedro.Constants;

import java.util.ArrayList;
import java.util.List;

@Autonomous
public class MoveForward extends LinearOpMode {
    RobotClass robotClass;
    @Override
    public void runOpMode() throws InterruptedException{
        robotClass = new RobotClass(hardwareMap);
        waitForStart();
        while (opModeIsActive()) {
            robotClass.frontRight.setPower(.25);
            robotClass.backRight.setPower(.25);
            robotClass.frontLeft.setPower(.25);
            robotClass.backLeft.setPower(.25);
        }
        robotClass.frontRight.setPower(0);
        robotClass.backRight.setPower(0);
        robotClass.frontLeft.setPower(0);
        robotClass.backLeft.setPower(0);
    }
}
