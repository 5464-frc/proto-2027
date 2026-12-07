// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.
package first.robot;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.wpilib.command3.Scheduler;
import org.wpilib.command3.Trigger;
import org.wpilib.driverstation.DriverStation;
import org.wpilib.epilogue.Epilogue;
import org.wpilib.epilogue.Logged;
import org.wpilib.framework.OpModeRobot;
import org.wpilib.system.DataLogManager;
import first.robot.examples.mechanisms.Clock;
import first.robot.constants.SwerveConstants;

@Logged
public class Robot extends OpModeRobot {
  MotorDaemon mDaemon = new MotorDaemon();

  /**
   * Constructs a new robot instance.
   */
  public Robot() {
    DataLogManager.start();
    DriverStation.startDataLog(DataLogManager.getLog());
  }

  /**
   * robot periodic code
   */
  @Override
  public void robotPeriodic() {
    Scheduler.getDefault().run();
    Epilogue.update(this);
  }
}
