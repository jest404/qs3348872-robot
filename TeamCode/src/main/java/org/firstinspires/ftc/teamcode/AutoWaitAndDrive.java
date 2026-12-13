package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "Auto: Wait and Drive Forward", group = "Autonomous")
public class AutoWaitAndDrive extends LinearOpMode {
    private static final double START_DELAY_SECONDS = 5.0;
    private static final double DRIVE_SECONDS = 1.0;
    private static final double DRIVE_POWER = 0.3;

    @Override
    public void runOpMode() {
        DcMotor leftMotor = hardwareMap.get(DcMotor.class, "MOTOR_L");
        DcMotor rightMotor = hardwareMap.get(DcMotor.class, "MOTOR_R");

        leftMotor.setDirection(DcMotor.Direction.REVERSE);
        rightMotor.setDirection(DcMotor.Direction.FORWARD);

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
        } finally {
            leftMotor.setPower(0);
            rightMotor.setPower(0);
        }
    }
}
