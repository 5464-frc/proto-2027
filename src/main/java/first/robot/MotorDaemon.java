package first.robot;

import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import org.wpilib.command3.Coroutine;
import org.wpilib.command3.Mechanism;
import org.wpilib.system.Filesystem;
import io.avaje.jsonb.Json.Ignore;
import swervelib.commands3.SwerveParser;
import yams.commands3.config.SwerveDriveConfig;
import yams.commands3.swerve.SwerveDrive;

public class MotorDaemon implements CommandFactory {
  /**
   * RequestType
   * used to determine handling / logging of request in the associated packet.
   */
  public enum RequestType {
    GET,
    POST,
    LOG
  }

  /**
   * Packet
   *
   * contains a function which is run using the yagsl-configured swerve system
   */
  public interface Packet {
    RequestType getRequestType();

    void execute(SwerveDrive sDrive, SwerveDriveConfig sDriveConfig);
  }

  /**
   * ServeMotor
   * functions as a method for getting/sending data to YAGSL & other implimented
   * motor libraries
   * internally contains a packet format, response list, and handler
   */
  private final class ServeMotor {
    /**
     * Packet
     *
     * GET Packets:
     *
     * POST Packets:
     *
     * LOG Packets:
     */
    private LinkedHashMap<UUID, Packet> requestList = new LinkedHashMap<>();

    @SuppressWarnings("unused")
    public UUID acceptRequest(Packet p) {
      UUID latest = UUID.randomUUID();
      requestList.put(latest, p);
      return latest;
    }

    Entry<UUID, Packet> getRequest() {
      return requestList.pollFirstEntry();
    }
  }

  private SwerveDriveConfig swerveConfig;
  private SwerveDrive yagslDrive;
  private Mechanism mechanism;
  ServeMotor serveRequests;

  public MotorDaemon(Mechanism m, String configPath) {
    mechanism = m;
    serveRequests = new ServeMotor();
    swerveConfig = new SwerveDriveConfig().withMechanism(mechanism);
    yagslDrive = SwerveParser.createSwerveDrive(new File(Filesystem.getDeployDirectory(), configPath), swerveConfig);
  }

  @Override
  public String commandName() {
    return "Motor Daemon Response / Updates";
  }

  @Override
  public Set<Mechanism> commandRequired() {
    return Set.of(mechanism);
  }

  @Override
  public void commandRun(Coroutine coroutine) {
    Entry<UUID, Packet> slice = serveRequests.getRequest();
    slice.getValue().execute(yagslDrive, swerveConfig);
  }
}
