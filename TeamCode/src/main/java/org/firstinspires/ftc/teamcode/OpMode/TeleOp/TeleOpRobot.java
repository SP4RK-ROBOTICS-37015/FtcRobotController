package org.firstinspires.ftc.teamcode.OpMode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.Hardware.Motors;

@TeleOp

public class TeleOpRobot extends OpMode {

    Motors motors = new Motors();

    @Override
    public void init() {

        motors.init(hardwareMap);
        telemetry.addData("INIT", "Pronto!");

    }

    @Override
    public void loop() {

        double speed = gamepad1.right_trigger; // Si legge il valore di pressione del Trigger Destro (da 0.0 a 1.0) per la variabile speed (per regolare la velocità)
        double speedSX = (gamepad1.left_stick_y + gamepad1.right_stick_x); // Si calcola la velocità del lato sinistro con la formula (forward + strafe)
        double speedDX = (gamepad1.left_stick_y - gamepad1.right_stick_x); // Si calcola la velocità del lato destro con la formula (forward - strafe)

        // Telemetria

        telemetry.addData("Speed", speed);
        telemetry.addData("LeftStickX -> ", gamepad1.left_stick_x);
        telemetry.addData("LeftStickY -> ", gamepad1.left_stick_y);
        telemetry.addData("RightStickX -> ", gamepad1.right_stick_x);
        telemetry.addData("RightStickY -> ", gamepad1.right_stick_y);

        // Movimenti avanti con eventuali rotazioni

        if(gamepad1.left_stick_y < -0.1) {
            motors.moveForward(speed);

            if(gamepad1.right_stick_x > 0.1 || gamepad1.right_stick_x < -0.1) {
                motors.moveFR(speedSX, speedDX);
            }
        }

        // Movimenti indietro con eventuali rotazioni

        else if(gamepad1.left_stick_y > 0.1) {
            motors.moveBack(speed);

            if(gamepad1.right_stick_x > 0.1 || gamepad1.right_stick_x < -0.1) {
                motors.moveBR(speedSX,speedDX);
            }

        }

        // Traslazioni a sinistra e destra

        else if(gamepad1.left_stick_x < -0.1) {
            motors.moveLeft(speed);
        }

        else if(gamepad1.left_stick_x > 0.1) {
            motors.moveRight(speed);
        }

        // Rotazioni a sinistra e destra

        else if(gamepad1.right_stick_x > 0.1) {
            motors.turnRight(speed);
        }
        
        else if(gamepad1.right_stick_x < -0.1) {
            motors.turnLeft(speed);
        }

        // Frena tutti i motori

        else {
            motors.stopMotors();
        }
    }
}