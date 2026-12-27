/* QS 33472 - OnlyMotors
TeleOP code that controls only MOTOR_L and MOTOR_R in case if robot can't do anything (insert jevil on wheelchair)
*/

package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "Only movement", group = "TeleOp") // Because I'm not the one who controls the robot I made name in list more common
public class OnlyMotors extends OpMode {
    private DcMotor leftMotor;
    private DcMotor rightMotor;

    @Override
    public void init() {
        leftMotor = hardwareMap.get(DcMotor.class, "MOTOR_L");
        rightMotor = hardwareMap.get(DcMotor.class, "MOTOR_R");

        leftMotor.setDirection(DcMotor.Direction.REVERSE);
        rightMotor.setDirection(DcMotor.Direction.FORWARD);

        telemetry.addData("Status", "Ready"); // in case if code fails on init
    }

    @Override
    public void loop() {
        double forward = -gamepad1.left_stick_y;
        double turn = gamepad1.left_stick_x;
        double leftPower = forward + turn;
        double rightPower = forward - turn;
        double maxPower = Math.max(1.0, Math.max(Math.abs(leftPower), Math.abs(rightPower)));
        leftPower /= maxPower;
        rightPower /= maxPower;

        leftMotor.setPower(leftPower);
        rightMotor.setPower(rightPower);

        // some debug info
        telemetry.addData("Left power", "%.2f", leftPower);
        telemetry.addData("Right power", "%.2f", rightPower);
    }

    @Override
    public void stop() {
        // preventing movements after stop in case if something goes wrong
        leftMotor.setPower(0);
        rightMotor.setPower(0);
    }
}
