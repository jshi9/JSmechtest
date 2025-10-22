package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "jsTest")
public class tut extends OpMode {
    DcMotor motor;

    @Override
    public void init() {
        motor = hardwareMap.get(DcMotor.class,"FR motor");
        telemetry.addData("Initialized:", "is a success");
    }

    @Override
    public void loop() {
        motor.setPower(gamepad1.left_stick_x);
    }
}
