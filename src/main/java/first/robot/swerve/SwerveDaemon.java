package first.robot.swerve;

import java.util.LinkedList;
import java.util.List;
import first.robot.constants.SwerveConstants;

public class SwerveDaemon {
  String name;
  boolean doLogging;
  int[] registeredClients = new int[SwerveConstants.SWERVE_CLIENT_COUNT];

  /**
   * constructor function
   * @param name
   * @return SwerveDaemon
   */
  public SwerveDaemon setName(String name) {
    this.name = name;
    return this;
  }

  /**
   * constructor function
   * @param doLogging
   * @return SwerveDaemon
   */
  public SwerveDaemon setLogging(boolean doLogging) {
    this.doLogging = doLogging;
    return this;
  }

  private void executeInstruction(SwerveInstruction i) {}

  /**
   * run before scheduler, commands may be sent to scheduler as a result of a instruction
   * @param clients
   */
  public void periodic(SwerveClient[] clients) {
    for (int clientID : registeredClients) {
      if (clients[clientID].queue.size() == 0) {
        continue;
      }
      executeInstruction(clients[clientID].queue.getFirst());
      clients[clientID].queue.removeFirst();
    }
  }
}
