package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.drive.DriveCommands;

public class MoveMechanism implements Mechanism {
    NextMotor rl = new NextMotor("rl");
    NextMotor rr = new NextMotor("rr");
    NextMotor fl = new NextMotor("fl");
    NextMotor fr = new NextMotor("fr");
    double yaw;





    IMU imu;

    double slowzone = 20;
    double deadzone = 0.05;

    void init(){
        rl.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
        rr.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
        fl.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
        fr.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);


    }



    double spin(Gamepad gamepad)
    {
        double drive = gamepad.left_stick_y;
        double yaw = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
        double target = Math.toDegrees(target = Math.atan2(-gamepad.left_stick_y,gamepad.left_stick_x));

        double moveAngle = target - yaw;
        if(moveAngle > 180)
        {
            moveAngle = moveAngle -360;
        }

        if(Math.abs(moveAngle) > slowzone)
        {
            return Math.signum(moveAngle);
        }
        else{
            return Math.abs(moveAngle) > deadzone? moveAngle/slowzone : 0;
        }
    }
}
