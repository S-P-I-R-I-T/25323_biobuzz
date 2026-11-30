package org.firstinspires.ftc.teamcode;

import androidx.annotation.NonNull;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import java.util.List;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.opmode.BulkReadHook;
import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;
import dev.nextftc.robot.opmode.OpModeHook;

@NextTeleop(name = "teleop")
public class TeleOP extends NextOpMode {
    Robot robot;
    public TeleOP(Robot robot) {
        super(robot, BulkReadHook.INSTANCE);
        this.robot = robot;
    }

    double yaw;
    double deno;
    double setPower;


    NextMotor rl = new NextMotor("rl");
    NextMotor rr = new NextMotor("rr");
    NextMotor fl = new NextMotor("fl");
    NextMotor fr = new NextMotor("fr");




    @Override
    public void start(){

    }

    @Override
    public void periodic(){


        double drive = -gamepad1.left_stick_y;
        double strafe = -gamepad1.left_stick_x;
        double turn =  robot.moveMechanism.spin(gamepad1);

        double x = strafe*Math.cos(-yaw)-drive*Math.sin(-yaw);
        double y = strafe*Math.sin(yaw)+drive*Math.cos(yaw);
        deno = Math.max(Math.hypot(x,y)+Math.abs(turn),1);

        boolean slowbutton = gamepad1.left_bumper;
        double power =  slowbutton? 0.35 : 0.7;

        fl.setPower((y+x+turn)/(deno*power));

    }
}
