package first.robot.tweakable;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.wpilib.telemetry.TelemetryLoggable;
import org.wpilib.util.protobuf.ProtobufSerializable;
import org.wpilib.util.struct.StructSerializable;

/**
 * Tweakables should be referred to through their instance in Robot.java
 * LoggingTweakable
 */
public final class LoggingTweakable {
  public List<Type> telemetryTypes = new ArrayList<>();

  public LoggingTweakable() {
    telemetryTypes.add(TelemetryLoggable.class);
    telemetryTypes.add(StructSerializable.class);
    telemetryTypes.add(ProtobufSerializable.class);
    telemetryTypes.add(TelemetryLoggable.class);
    telemetryTypes.add(Boolean.class);
    telemetryTypes.add(Float.class);
    telemetryTypes.add(Double.class);
    telemetryTypes.add(Byte.class);
    telemetryTypes.add(Short.class);
    telemetryTypes.add(Integer.class);
    telemetryTypes.add(Long.class);
    telemetryTypes.add(Number.class);
    telemetryTypes.add(String.class);
  }
}
