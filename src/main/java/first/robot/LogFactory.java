package first.robot;

import java.lang.reflect.Type;
import first.robot.constants.GlobalConstants;

/**
 * LogFactory
 * wrapper for logging that takes into account potentially changing backend, and conditional logging based off of OpMode / other factors
 */
public class LogFactory {
  public enum GenericLogLevel {
    // probably shouldn't *ever* actually be used
    NOTHING(0),
    // maybe during comp / if performance becomes an issue
    MINIMAL(1),
    // self explanatory
    COMP(2),
    // only cases in which sysout/syserr could hypothetically be used
    DEBUG(3),
    EVERBEARING(4);
    private Integer power;

    GenericLogLevel(Integer i) {
      this.power = i;
    }

    Integer powerof() {
      return power;
    }
  }

  /**
   * LogItem
   */
  public class LogItem<T> {
    T value;
    GenericLogLevel level = GlobalConstants.DEFAULT_LOG_LEVEL;

    LogItem(T value) {
      this.value = value;
    }

    LogItem(T value, GenericLogLevel level) {
      this.value = value;
      this.level = level;
    }
  }

  /**
   * Logger
   */
  public interface Logger {
    boolean isAcceptableType(Type t);

    void log(LogItem<?> l);
  }
}
