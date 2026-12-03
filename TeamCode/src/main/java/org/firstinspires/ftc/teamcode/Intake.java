package org.firstinspires.ftc.teamcode;

import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;

import dev.nextftc.hardware.actuators.NextMotor;

public class Intake {


    double moterpower;

    NextMotor Intake = new NextMotor("Intake");

    void Init()
    {
        Intake.setDirection(NextMotor.ZeroPowerBehavior.BRAKE);
    }


    void Inaking()
    {

    }





}
