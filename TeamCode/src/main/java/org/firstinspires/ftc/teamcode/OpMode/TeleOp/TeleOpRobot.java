package org.firstinspires.ftc.teamcode.OpMode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.hardware.motorspark;


@TeleOp

public class TeleOpRobot extends OpMode {

    motorspark motors = new motorspark();

    @Override
    public void init() {

        motors.init(hardwareMap);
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

        motors.movement(speed_fl, speed_fr, speed_bl, speed_br);



    }
}