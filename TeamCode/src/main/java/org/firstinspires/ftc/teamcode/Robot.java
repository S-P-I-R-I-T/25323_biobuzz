package org.firstinspires.ftc.teamcode;


import java.util.Set;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;
import dev.nextftc.robot.opmode.NextTeleop;

public class Robot implements NextRobot {
    MoveMechanism moveMechanism = new MoveMechanism();
    @Override
    public Set<Mechanism> getMechanisms() {return Set.of(moveMechanism);}
}
