@TeleOp
public class ShooterRPM extends LinearOpMode {

    private DcMotor shooter;

    @Override
    public void runOpMode() throws InterruptedException {
        shooter = hardwareMap.get(DcMotor.class, "shooter");
        shooter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        waitForStart();

        long lastTime = System.currentTimeMillis();
        int lastTicks = shooter.getCurrentPosition();

        shooter.setPower(0.8); // liga a 80%

        while (opModeIsActive()) {
            int currentTicks = shooter.getCurrentPosition();
            long currentTime = System.currentTimeMillis();

            int deltaTicks = currentTicks - lastTicks;
            double deltaTime = (currentTime - lastTime) / 1000.0; // em segundos

            // ⚙️ Cada rotação = 4 ticks no motor HD Hex
            double rotacoesPorSegundo = (deltaTicks / 4.0) / deltaTime;
            double rpm = rotacoesPorSegundo * 60.0;

            telemetry.addData("Ticks totais", currentTicks);
            telemetry.addData("RPM", rpm);
            telemetry.update();

            // atualiza pra próxima leitura
            lastTicks = currentTicks;
            lastTime = currentTime;
        }
    }
}
