import  org.firstinspires.ftc.teamcode.hardware.robot.RobotHardware;

import com.acmerobotics.roadrunner.SleepAction;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.teamcode.opmode.tests.motor_test;
import org.firstinspires.ftc.teamcode.hardware.subsytems.DriveBaseSubsytem;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;


@TeleOp(name = "SHIN", group = "Teste")
public class SHIN extends LinearOpMode {

    public DcMotorEx MSH,MIT    ;
    ElapsedTime time = new ElapsedTime();


    @Override
    public void runOpMode() throws InterruptedException {


        MSH = hardwareMap.get(DcMotorEx.class,"MEF");
        MIT = hardwareMap.get(DcMotorEx.class,"MET");
        //MEF.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        waitForStart();

        boolean triggerprs = false;
        boolean shon = false;

        while (opModeIsActive()) {

            double triggerrt = gamepad2.right_trigger;
            if (time.seconds() > 2) {


                if (triggerrt > 0.05 && !triggerprs) {
                    shon = !shon;
                    triggerprs = true;
                    time.reset();
                } else if (triggerrt > 0.05 && triggerprs) {
                    triggerprs = false;
                    shon = true;
                    time.reset();
                }
            }
               if (shon){
                   MSH.setPower(0.8);
               }else {
                   MSH.setPower(0);
               }

            if (gamepad2.left_bumper){
                   MIT.setPower(-0.6);
               }else {
                   MIT.setPower(0);
               }
        }
    }
}
