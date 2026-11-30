package first.robot.swerve;

import java.util.LinkedList;
import java.util.List;

/**
 * registering a client also requires setting its index as a client in the daemon !!
 * SwerveClient
 */
public class SwerveClient {
  String name;
  boolean doLogging;
  List<SwerveInstruction> queue = new LinkedList<>();

  /**
   * constructor function
   * @param name
   * @return SwerveClient
   */
  SwerveClient setName(String name) {
    this.name = name;
    return this;
  }

  /**
   * constructor function
   * @param doLogging
   * @return SwerveClient
   */
  SwerveClient setLogging(boolean doLogging) {
    this.doLogging = doLogging;
    return this;
  }
}
