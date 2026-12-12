package first.robot.packets;

import first.robot.MotorDaemon.Packet;
import first.robot.MotorDaemon.RequestType;
import yams.commands3.config.SwerveDriveConfig;
import yams.commands3.swerve.SwerveDrive;

public class Periodic implements Packet {
  @Override
  public void execute(SwerveDrive sDrive, SwerveDriveConfig sDriveConfig) {
    sDrive.simIterate();
  }

  @Override
  public RequestType getRequestType() {
    return RequestType.POST;
  }
}
