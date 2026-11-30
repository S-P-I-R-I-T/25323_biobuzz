package org.firstinspires.ftc.teamcode.sketch;

import androidx.annotation.NonNull;

import java.util.Collections;
import java.util.Set;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;

public class NextRobotTest implements NextRobot{
    TestMechanism test = new TestMechanism();
    @Override
    public Set<Mechanism> getMechanisms() {
        return Set.of(test);
    }
}