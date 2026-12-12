// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.
package first.robot;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.UUID;
import org.jspecify.annotations.NonNull;
import org.wpilib.command3.Scheduler;
import org.wpilib.command3.Trigger;
import org.wpilib.driverstation.DriverStation;
import org.wpilib.epilogue.Epilogue;
import org.wpilib.epilogue.Logged;
import org.wpilib.framework.OpModeRobot;
import org.wpilib.hardware.hal.HALUtil;
import org.wpilib.system.DataLogManager;
import org.wpilib.telemetry.Telemetry;
import first.robot.LogFactory.LogItem;
import first.robot.LogFactory.Logger;
import first.robot.constants.SimulationConstants;
import first.robot.mechanisms.SwerveMechanism;
import first.robot.tweakable.LoggingTweakable;
import first.robot.tweakable.SimulationTweakable;
import yams.core.motorcontrollers.simulation.BatterySim;

@Logged
public class Robot extends OpModeRobot {
  // triggers
  SimTrigger sendPacket = new SimTrigger(false, "Send Packet");
  Trigger sendPacketTrigger = new Trigger(sendPacket.call());
  // tweakables
  SimulationTweakable simulationTweakable;
  LoggingTweakable loggingTweakable = new LoggingTweakable();
  // mechanisms
  SwerveMechanism swerveMechanism = new SwerveMechanism();
  // logging
  LogFactory primaryLogging = new LogFactory();
  Logger telemetryLogger = new Logger() {
    public boolean isAcceptableType(Type t) {
      return loggingTweakable.telemetryTypes.contains(t);
    }

    public void log(String name, LogFactory.LogItem<?> l) {
      if (isAcceptableType(l.value.getClass())) {
        Telemetry.log(name, l.value);
      } else {
        Telemetry.log(name, "attempted to log invalid type" + l.value.getClass().toString());
      }
    }
  };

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
