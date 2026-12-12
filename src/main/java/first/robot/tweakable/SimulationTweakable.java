package first.robot.tweakable;

import org.wpilib.math.interpolation.InterpolatingDoubleTreeMap;

/**
 * Tweakables should be referred to through their instance in Robot.java
 * SimulationTweakable
 */
public final class SimulationTweakable {
  public InterpolatingDoubleTreeMap wornBatteryCurve = new InterpolatingDoubleTreeMap();

  public SimulationTweakable() {
    wornBatteryCurve.put(0.00, 6.0);
    wornBatteryCurve.put(0.05, 6.5);
    wornBatteryCurve.put(0.10, 9.5);
    wornBatteryCurve.put(0.20, 10.2);
    wornBatteryCurve.put(0.40, 10.6);
    wornBatteryCurve.put(0.60, 10.9);
    wornBatteryCurve.put(0.80, 11.2);
    wornBatteryCurve.put(0.90, 11.4);
    wornBatteryCurve.put(1.00, 11.6);
  }
}
