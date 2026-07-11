package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.TelemetryManager;
import com.bylazar.telemetry.PanelsTelemetry;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.follower.Follower;
import com.pedropathing.paths.PathChain;
import com.pedropathing.geometry.Pose;

@Autonomous(name = "Pedro Pathing Autonomous", group = "Autonomous")
@Configurable // Panels
public class PedroAutonomous extends OpMode {
  private TelemetryManager panelsTelemetry; // Panels Telemetry instance
  public Follower follower; // Pedro Pathing follower instance
  private int pathState; // Current autonomous path state (state machine)
  private Paths paths; // Paths defined in the Paths class

  @Override
  public void init() {
    panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();

    follower = Constants.createFollower(hardwareMap);
    follower.setStartingPose(new Pose(72, 8, Math.toRadians(90)));

    paths = new Paths(follower); // Build paths

    panelsTelemetry.debug("Status", "Initialized");
    panelsTelemetry.update(telemetry);
  }

  @Override
  public void loop() {
    follower.update(); // Update Pedro Pathing
    pathState = autonomousPathUpdate(); // Update autonomous state machine

    // Log values to Panels and Driver Station
    panelsTelemetry.debug("Path State", pathState);
    panelsTelemetry.debug("X", follower.getPose().getX());
    panelsTelemetry.debug("Y", follower.getPose().getY());
    panelsTelemetry.debug("Heading", follower.getPose().getHeading());
    panelsTelemetry.update(telemetry);
  }

  public static class Paths {
    public PathChain MainChain;

    public Paths(Follower follower) {
      MainChain = follower.pathBuilder()
          .addPath(
            new BezierCurve(
              new Pose(56.984, 8.984),
            new Pose(64.761, 39.547),
            new Pose(17.380, 35.088)
            )
          )
          .setLinearHeadingInterpolation(Math.toRadians(90), Math.toRadians(180))
          .addPath(
            new BezierLine(
              new Pose(17.380, 35.088),
            new Pose(53.379, 13.921)
            )
          )
          .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(60))
          .setReversed()
          .addPath(
            new BezierCurve(
              new Pose(53.379, 13.921),
            new Pose(75.717, 58.486),
            new Pose(19.956, 58.465)
            )
          )
          .setLinearHeadingInterpolation(Math.toRadians(90), Math.toRadians(180))
          .addPath(
            new BezierCurve(
              new Pose(19.956, 58.465),
            new Pose(52.960, 48.041),
            new Pose(66.733, 19.840)
            )
          )
          .setLinearHeadingInterpolation(Math.toRadians(90), Math.toRadians(62))
          .setReversed()
          .addPath(
            new BezierCurve(
              new Pose(66.733, 19.840),
            new Pose(81.665, 83.442),
            new Pose(23.504, 82.083)
            )
          )
          .setTangentHeadingInterpolation()
          .addPath(
            new BezierLine(
              new Pose(23.504, 82.083),
            new Pose(54.813, 80.495)
            )
          )
          .setLinearHeadingInterpolation(Math.toRadians(90), Math.toRadians(35))
          .setReversed()
          .addPath(
            new BezierLine(
              new Pose(54.813, 80.495),
            new Pose(56.278, 102.354)
            )
          )
          .setTangentHeadingInterpolation()
          .build();
    }
  }

  public int autonomousPathUpdate() {
    // Add your state machine Here
    // Access paths with paths.pathName
    // Refer to the Pedro Pathing Docs (Auto Example) for an example state machine
    return 0;
  }
}
