package first.robot;

import java.util.UUID;
import first.robot.MotorDaemon.ServeMotor.Packet;

public class MotorClient {
  <T> UUID sendRequest(MotorDaemon d, Packet<T> send) {
    return MotorDaemon.ServeMotor.acceptRequest(send);
  }
}
