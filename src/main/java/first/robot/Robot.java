// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.
package first.robot;

import org.wpilib.backend.NetworkTablesTelemetryBackend;
import org.wpilib.command3.Command;
import org.wpilib.command3.Coroutine;
import org.wpilib.command3.Mechanism;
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
import first.robot.constants.SimulationConstants;
import first.robot.mechanisms.SwerveMechanism;
import first.robot.tweakable.SimulationTweakable;
import yams.core.motorcontrollers.simulation.BatterySim;

@Logged
public class Robot extends OpModeRobot {
  SimTrigger sendPacket = new SimTrigger(false, "Send Packet");
  Trigger sendPacketTrigger = new Trigger(sendPacket.call());
  Trigger periodic = new Trigger(() -> true);
  SimulationTweakable simulationTweakable;
  SwerveMechanism swerveMechanism = new SwerveMechanism();

  /**
   * Constructs a new robot instance.
   */
  public Robot() {
    DataLogManager.start();
    DriverStation.startDataLog(DataLogManager.getLog());
    Scheduler.getDefault().schedule(swerveMechanism.getDefaultCommand());

    if (isSimulation()) {
      simulationTweakable = new SimulationTweakable();

      BatterySim.replaceSOCInterpolation(simulationTweakable.wornBatteryCurve);
      BatterySim.enableDischarge(SimulationConstants.BATTERY_CAPACITY_AH, SimulationConstants.BATTERY_NOMVOLT, SimulationConstants.BATTERY_NOMRES);
    }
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
