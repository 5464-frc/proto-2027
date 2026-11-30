// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.
package first.robot;

import org.wpilib.command3.Scheduler;
import org.wpilib.command3.Trigger;
import org.wpilib.framework.OpModeRobot;
import dev.doglog.DogLog;
import dev.doglog.DogLogOptions;
import first.robot.examples.mechanisms.Clock;
import first.robot.constants.SwerveConstants;

public class Robot extends OpModeRobot {
  /**
   * Constructs a new robot instance.
   */
  public Robot() {
    DogLog.setOptions(new DogLogOptions().withCaptureDs(true));
  }

  /**
   * robot periodic code
   */
  @Override
  public void robotPeriodic() {
    Scheduler.getDefault().run();
  }
}
