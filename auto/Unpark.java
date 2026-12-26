/**
 * QS 33472 - unpark.java
 * This is code for the robot when it is in a state where it can't do anything
 * during the autonomous period, so we can at least get an unparking score.
 */

package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "Unpark", group = "Autonomous")
public class Unpark extends LinearOpMode {
    private static final double START_DELAY_SECONDS = 5.0; // How long the robot waits.
    private static final double DRIVE_SECONDS = 1.0; // Because I didn't want to calculate how far the robot should go, I just used time in seconds instead.
    private static final double DRIVE_POWER = 0.3; // How much power is applied to the motors.

    @Override
    public void runOpMode() {
        DcMotor leftMotor = hardwareMap.get(DcMotor.class, "MOTOR_L");
        DcMotor rightMotor = hardwareMap.get(DcMotor.class, "MOTOR_R");

        leftMotor.setDirection(DcMotor.Direction.REVERSE);
        rightMotor.setDirection(DcMotor.Direction.FORWARD);

        // A little remark so I can see if the code fails during initialization.
        telemetry.addData("Status", "Ready");
        telemetry.update();

        waitForStart();

        try {
            if (opModeIsActive()) {
                sleep((long) (START_DELAY_SECONDS * 1000));
            }

            if (opModeIsActive()) {
                ElapsedTime driveTimer = new ElapsedTime();
                leftMotor.setPower(DRIVE_POWER);
                rightMotor.setPower(DRIVE_POWER);

                while (opModeIsActive() && driveTimer.seconds() < DRIVE_SECONDS) {
                    idle();
                }
            }
        } finally { // This part of the code is meant to prevent movement after the program finishes. I know RobotController does this by itself, but I don't want to be blamed if something goes wrong, so yeah.
            leftMotor.setPower(0);
            rightMotor.setPower(0);
        }
    }
}