package first.robot;

import java.io.File;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Optional;
import java.util.UUID;
import org.jspecify.annotations.NonNull;
import org.wpilib.command3.Coroutine;
import org.wpilib.system.Filesystem;
import first.robot.MotorDaemon.ServeMotor.Packet;
import swervelib.commands3.SwerveParser;
import yams.commands3.config.SwerveDriveConfig;
import yams.commands3.swerve.SwerveDrive;

public class MotorDaemon implements CommandFactory {
  /**
   * ServeMotor
   * functions as a method for getting/sending data to YAGSL & other implimented motor libraries
   * internally contains a packet format, response list, and handler
   */
  public static class ServeMotor {
    enum RequestType {
      GET,
      POST,
      LOG
    }

    /**
     * Packet
     *
     * GET Packets:
     *
     * POST Packets:
     *
     * LOG Packets:
     *  T *should* be a LinkedHashMap<String,data>
     *  all items in map will be logged.
     */
    class Packet<T> {
      RequestType requestType;
      Optional<T> data = Optional.empty();

      Packet(T data, RequestType type) {
        if (data != null) {
          this.data = Optional.of(data);
        }

        this.requestType = type;
      }
    }

    static HashMap<UUID, Packet<?>> requestHashMap = new HashMap<>(16);
    static LinkedList<UUID> requestOrder = new LinkedList<>();
    static HashMap<UUID, Optional<Packet<?>>> returnHashMap = new HashMap<>(16);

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
        //TODO: actually log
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

  static <T, C> Optional<C> castPacketData(Packet<T> input, Type returnType) {
    if (input.data.isEmpty()) {
      return Optional.empty();
    }

    if (input.data.get().getClass() != returnType) {
      return Optional.empty();
    }
    return Optional.empty();
  }

  SwerveDriveConfig swerveConfig = new SwerveDriveConfig().withMechanism(null);
  SwerveDrive yagslDrive = SwerveParser.createSwerveDrive(new File(Filesystem.getDeployDirectory(), "swerve/base"), swerveConfig);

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
      coroutine.yield();
    }
  }
}
