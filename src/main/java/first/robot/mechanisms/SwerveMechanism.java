package first.robot.mechanisms;

import java.util.function.BooleanSupplier;
import org.wpilib.command3.Mechanism;
import org.wpilib.command3.Scheduler;
import org.wpilib.system.Notifier;
import first.robot.MotorDaemon;

public class SwerveMechanism implements Mechanism {
  public MotorDaemon motorDaemon = new MotorDaemon(this, "swerve/base");
  BooleanSupplier pauseDaemon = () -> true;

  public SwerveMechanism() {
    setDefaultCommand(motorDaemon.commandInvoke());
  }
}
