// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.
package first.robot;

import org.wpilib.backend.NetworkTablesTelemetryBackend;
import org.wpilib.command3.Command;
import org.wpilib.command3.Scheduler;
import org.wpilib.command3.Trigger;
import org.wpilib.driverstation.DriverStation;
import org.wpilib.epilogue.Epilogue;
import org.wpilib.epilogue.Logged;
import org.wpilib.framework.OpModeRobot;
import org.wpilib.networktables.NetworkTableInstance;
import org.wpilib.system.DataLogManager;
import org.wpilib.telemetry.Telemetry;
import org.wpilib.telemetry.TelemetryBackend;
import org.wpilib.telemetry.TelemetryTable;

import first.robot.MotorDaemon.Packet;

@Logged
public class Robot extends OpModeRobot {
  MotorDaemon mDaemon = new MotorDaemon();
  SimTrigger sendPacket = new SimTrigger(false, "Send Packet");
  Trigger sendPacketTrigger = new Trigger(sendPacket.call());
  Trigger periodic = new Trigger(() -> true);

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
