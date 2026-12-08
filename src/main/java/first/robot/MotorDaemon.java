package first.robot;

import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.wpilib.command3.Command;
import org.wpilib.command3.Coroutine;
import org.wpilib.telemetry.Telemetry;

public class MotorDaemon implements CommandFactory {
  static class Packet<T> {
    RequestType requestType;
    Optional<T> data = Optional.empty();

    Packet(T data, RequestType type) {
      if (data != null) {
        this.data = Optional.of(data);
      }

      this.requestType = type;
    }
  }

  enum RequestType {
    GET,
    POST,
    LOG
  }

  /**
   * ServeMotor
   * functions as a method for getting/sending data to YAGSL & other implimented
   * motor libraries
   * internally contains a packet format, response list, and handler
   */
  public static class ServeMotor {

    /**
     * Packet
     *
     * GET Packets:
     *
     * POST Packets:
     *
     * LOG Packets:
     * T *should* be a LinkedHashMap<String,data>
     * all items in map will be logged.
     */

    static Map<UUID, Packet<?>> requestHashMap = new HashMap<>(16);
    static List<UUID> requestOrder = new LinkedList<>();
    static Map<UUID, Optional<Packet<?>>> returnHashMap = new HashMap<>(16);

    public static <T> UUID acceptRequest(Packet<T> request) {
      UUID requestId = UUID.randomUUID();
      requestHashMap.put(requestId, request);
      requestOrder.add(requestId);
      returnHashMap.put(requestId, Optional.empty());
      return requestId;
    }

    public <T> Optional<Packet<T>> getReturnValue(Type t, UUID id) {
      Optional<Packet<?>> fetchValue = returnHashMap.get(id);
      // o(n) request in linked list isn't ideal
      if (fetchValue.isEmpty()) {
        return Optional.empty();
      }
      if (fetchValue.get().getClass() != t) {
        // TODO: actually log
        System.err.println("Mismatch in response type");
        return Optional.empty();
      }
      return Optional.of(castPacket(fetchValue.get()));
    }
  }

  // ONLY USE WHEN CHECKED
  @SuppressWarnings("unchecked")
  private static <T> Packet<T> castPacket(Packet<?> input) {
    return (Packet<T>) input;
  }

  /*
   * TODO: actually generate the json needed for this
   * SwerveDriveConfig swerveConfig = new SwerveDriveConfig().withMechanism(null);
   * SwerveDrive yagslDrive = SwerveParser.createSwerveDrive(new
   * File(Filesystem.getDeployDirectory(), "swerve/base"), swerveConfig);
   */
  private <T> Optional<Packet<?>> executeRequest(Packet<T> packet) {
    Optional<Packet<?>> returnValue = Optional.empty();
    switch (packet.requestType) {
      case GET:
        break;
      case POST:
        break;
      case LOG:
        break;
    }

    return returnValue;
  }

  @Override
  public String commandName() {
    return "Motor Daemon Response / Updates";
  }

  @Override
  public void commandRun(Coroutine coroutine) {
    while (!ServeMotor.requestOrder.isEmpty()) {
      UUID iterationKey = ServeMotor.requestOrder.getFirst();
      ServeMotor.returnHashMap.put(iterationKey, executeRequest(ServeMotor.requestHashMap.get(iterationKey)));
      Telemetry.log("LatestServedPacket", iterationKey.toString());
      coroutine.yield();
    }
  }

  @Override
  public Command commandInvoke() {
    // TODO Auto-generated method stub
    return CommandFactory.super.commandInvoke();
  }
}
