package first.robot.packets;

import first.robot.MotorDaemon.Packet;
import first.robot.MotorDaemon.RequestType;
import yams.commands3.config.SwerveDriveConfig;
import yams.commands3.swerve.SwerveDrive;

public final class Generics {
  public final Packet EMPTY_POST = new Packet() {
    public void execute(SwerveDrive sDrive, SwerveDriveConfig sDriveConfig) {}

    public first.robot.MotorDaemon.RequestType getRequestType() {
      return RequestType.POST;
    }
  };
  public final Packet EMPTY_GET = new Packet() {
    public void execute(SwerveDrive sDrive, SwerveDriveConfig sDriveConfig) {}

    public first.robot.MotorDaemon.RequestType getRequestType() {
      return RequestType.GET;
    }
  };
  public final Packet EMPTY_LOG = new Packet() {
    public void execute(SwerveDrive sDrive, SwerveDriveConfig sDriveConfig) {}

    public first.robot.MotorDaemon.RequestType getRequestType() {
      return RequestType.LOG;
    }
  };
}
