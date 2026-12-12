package first.robot.packets;

import org.wpilib.math.kinematics.ChassisVelocities;
import first.robot.MotorDaemon.Packet;
import first.robot.MotorDaemon.RequestType;
import yams.commands3.config.SwerveDriveConfig;
import yams.commands3.swerve.SwerveDrive;

public class Drive implements Packet {
  private ChassisVelocities velocity = new ChassisVelocities(0, 0, 0);

  Drive(ChassisVelocities velocity) {
    this.velocity = velocity;
  }

  @Override
  public void execute(SwerveDrive sDrive, SwerveDriveConfig sDriveConfig) {
    sDrive.setFieldRelativeChassisSpeeds(velocity);
  }

  @Override
  public RequestType getRequestType() {
    return RequestType.POST;
  }
}
