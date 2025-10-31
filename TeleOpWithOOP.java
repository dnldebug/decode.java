package org.firstinspires.ftc.teamcode.opmode.tests;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.hardware.subsytems.DriveBaseSubsytem;
import org.firstinspires.ftc.teamcode.interfaces.OptimizedTeleOp;
import org.firstinspires.ftc.teamcode.hardware.robot.RobotHardware;
import org.firstinspires.ftc.teamcode.opmode.tests.SHIN;
@TeleOp(name = "Bluu")
public class TeleOPtest extends OptimizedTeleOp {
    DriveBaseSubsytem DriveBase;
    RobotHardware Robot;
    SHIN Shin;

    @Override
    public void init() {
        DriveBase = new DriveBaseSubsytem(Robot);
        DriveBase.init();
        Shin = new SHIN();
        Shin.init();
    }


    public void loop() {
        DriveBase.periodic();
        gamepad2Keybinds();

        keybinds();
    }

    @Override
    public void keybinds() {

            gamepad1Keybinds();
            gamepad2Keybinds();

    }

    public void gamepad1Keybinds(){
        DriveBase.robotGyroMove(gamepad1.right_trigger-gamepad1.left_trigger,gamepad1.left_stick_x, gamepad1.right_stick_x);
    }

    public void gamepad2Keybinds() {


    }
