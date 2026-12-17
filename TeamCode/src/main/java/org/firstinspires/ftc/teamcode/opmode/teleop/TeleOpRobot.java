package org.firstinspires.ftc.teamcode.opmode.teleop;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.hardware.Imu;
import org.firstinspires.ftc.teamcode.hardware.MotorWheels;


@TeleOp

public class TeleOpRobot extends OpMode {

    private MotorWheels motors;

    @Override
    public void init() {

        motors = new MotorWheels(hardwareMap);
        telemetry.addData("INIT", "Pronto!");

    }

    @Override
    public void loop() {


        double x =   gamepad1.left_stick_y; // (Avanti e dietro)
        double y = - gamepad1.left_stick_x; // (Strafe)
        double r = - gamepad1.right_stick_x; // (Rotation)
        
        double speed_fl = x + y + r;
        double speed_fr = x - y - r;
        double speed_bl = x - y + r;
        double speed_br = x + y - r;
        double speed_in = gamepad1.right_trigger - gamepad1.left_trigger;


        // Movimenti del robot

        double max = Math.max(
                1.0,
                Math.max(
                        Math.max(Math.abs(speed_fl), Math.abs(speed_fr)),
                        Math.max(Math.abs(speed_bl), Math.abs(speed_br))
                )
        );

        // Normalizzazione: conserva i rapporti tra le potenze.

        speed_fl /= max;
        speed_fr /= max;
        speed_bl /= max;
        speed_br /= max;

        motors.movement(speed_fl, speed_fr, speed_bl, speed_br, speed_in);



    }
}