package org.firstinspires.ftc.teamcode.hardware;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class MotorWheels {

    private DcMotor motorFrontLeft, motorFrontRight, motorBackLeft, motorBackRight, motorIntake;

    public MotorWheels(HardwareMap hwMap) { /* Dichiarazione delle variabili dei motori a partire dall configuration file con la funzione hwMap.get*/

        motorFrontLeft = hwMap.get(DcMotor.class, "frontLeft");
        motorFrontRight = hwMap.get(DcMotor.class, "frontRight");
        motorBackLeft = hwMap.get(DcMotor.class, "backLeft");
        motorBackRight = hwMap.get(DcMotor.class, "backRight");
        motorIntake = hwMap.get(DcMotor.class, "intake");
    }

    /* Creazione dei metodi per i movimenti dei motori */

    public void movement(double speed_fl, double speed_fr, double speed_bl, double speed_br, double speed_in) {

        motorFrontLeft.setDirection(DcMotor.Direction.FORWARD);
        motorFrontRight.setDirection(DcMotor.Direction.FORWARD);
        motorBackLeft.setDirection(DcMotor.Direction.FORWARD);
        motorBackRight.setDirection(DcMotor.Direction.REVERSE);
        motorIntake.setDirection(DcMotor.Direction.FORWARD);

        motorFrontLeft.setPower(speed_fl);
        motorFrontRight.setPower(speed_fr);
        motorBackLeft.setPower(speed_bl);
        motorBackRight.setPower(speed_br);
        motorIntake.setPower(speed_in);
    }

}

