// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.constants;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.GravityTypeValue;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.signals.StaticFeedforwardSignValue;

import edu.wpi.first.units.Units;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.Distance;

/** Add your docs here. */
public class ConstPositional {
  public static final double STOP = 0;

  public static final Distance PREP_SWITCH = Units.Inches.of(20); // TODO:GET ACTUAL VALUE
  public static final double FORK_OUT = 0.2;
  public static final Distance CLIMB = Units.Inches.of(65);
  public static final Distance PREP_CLIMB = Units.Inches.of(85); // TODO:GET ACTUAL VALUE
  public static final Distance PREP_EXCHANGE_HEIGHT = Units.Inches.of(0);
  public static final Distance PREP_TIPPED_UP_2_LAYERS_HEIGHT = Units.Inches.of(79);
  public static final Distance PREP_TIPPED_UP_SCALE_HEIGHT = Units.Inches.of(70);
  public static final Distance PREP_TIPPED_DOWN_SCALE_HEIGHT = Units.Inches.of(50);
  public static final Distance PREP_LEVELED_2_LAYERS_HEIGHT = Units.Inches.of(71);
  public static final Distance PREP_TIPPED_DOWN_2_LAYERS_HEIGHT = Units.Inches.of(61);
  public static final Distance PREP_SCALE_HEIGHT = Units.Inches.of(60);
  public static final Distance LIFT_DETECTION_TOLERANCE = Units.Inches.of(.5);

  public static final Angle PIVOT_ZERO = Units.Degrees.of(0);
  public static final Angle PIVOT_CUBE_COLLECTED = Units.Degrees.of(90);
  public static final Angle PIVOT_PREP_SCORING = Units.Degrees.of(173);
  public static final Angle PREP_BUDDY_CLIMB_ANGLE = Units.Degrees.of(70);

  public static final Distance ZERO = Units.Inches.of(0);
  public static final Distance PREP_INTAKE_LV1_HEIGHT = Units.Inches.of(0); // TODO:GET ACTUAL VALUE
  public static final Distance PREP_INTAKE_LV2_HEIGHT = Units.Inches.of(15); // TODO:GET ACTUAL VALUE
  public static final Distance PREP_INTAKE_LV3_HEIGHT = Units.Inches.of(20); // TODO:GET ACTUAL VALUE
  public static final Distance PREP_INTAKE_PORTAL = Units.Inches.of(5); // TODO:GET ACTUAL VALUE

  public static TalonFXConfiguration WEST_LIFT_CONFIG = new TalonFXConfiguration();
  public static TalonFXConfiguration EAST_LIFT_CONFIG = new TalonFXConfiguration();
  public static TalonFXConfiguration FORK_CONFIG = new TalonFXConfiguration();
  public static TalonFXConfiguration INTAKE_PIVOT_CONFIG = new TalonFXConfiguration();

  public static int INTAKE_PIVOT_SLOT_SLOW = 1;
  public static int INTAKE_PIVOT_SLOT_FAST = 0;
  static {
    // Configure TalonFXConfiguration objects here
    FORK_CONFIG.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    FORK_CONFIG.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
    FORK_CONFIG.SoftwareLimitSwitch.ForwardSoftLimitEnable = true;
    FORK_CONFIG.SoftwareLimitSwitch.ForwardSoftLimitThreshold = Units.Degrees.of(0).in(Units.Degrees);
    FORK_CONFIG.SoftwareLimitSwitch.ReverseSoftLimitEnable = true;
    FORK_CONFIG.SoftwareLimitSwitch.ReverseSoftLimitThreshold = Units.Degrees.of(0).in(Units.Degrees);
    FORK_CONFIG.Slot0.GravityType = GravityTypeValue.Elevator_Static;
    FORK_CONFIG.Slot0.kP = 0;
    FORK_CONFIG.Slot0.kI = 0;
    FORK_CONFIG.Slot0.kD = 0;
    FORK_CONFIG.Slot0.kS = 0;
    FORK_CONFIG.Slot0.kG = 0;
    FORK_CONFIG.Slot0.StaticFeedforwardSign = StaticFeedforwardSignValue.UseClosedLoopSign;
    FORK_CONFIG.Feedback.SensorToMechanismRatio = 0;
    FORK_CONFIG.MotionMagic.MotionMagicCruiseVelocity = 0;
    FORK_CONFIG.MotionMagic.MotionMagicAcceleration = 0;
    FORK_CONFIG.MotionMagic.MotionMagicExpo_kV = 0.05;
    FORK_CONFIG.MotionMagic.MotionMagicExpo_kA = 0.00;
    FORK_CONFIG.CurrentLimits.SupplyCurrentLimitEnable = true;
    FORK_CONFIG.CurrentLimits.SupplyCurrentLowerLimit = 30;
    FORK_CONFIG.CurrentLimits.SupplyCurrentLimit = 60;
    FORK_CONFIG.CurrentLimits.SupplyCurrentLowerTime = 1;

    WEST_LIFT_CONFIG.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    WEST_LIFT_CONFIG.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
    WEST_LIFT_CONFIG.SoftwareLimitSwitch.ForwardSoftLimitEnable = true;
    WEST_LIFT_CONFIG.SoftwareLimitSwitch.ForwardSoftLimitThreshold = Units.Inches.of(80).in(Units.Inches);
    WEST_LIFT_CONFIG.SoftwareLimitSwitch.ReverseSoftLimitEnable = true;
    WEST_LIFT_CONFIG.SoftwareLimitSwitch.ReverseSoftLimitThreshold = Units.Inches.of(0).in(Units.Inches);
    WEST_LIFT_CONFIG.Slot0.GravityType = GravityTypeValue.Elevator_Static;
    WEST_LIFT_CONFIG.Slot0.kP = 1;
    WEST_LIFT_CONFIG.Slot0.kI = 0;
    WEST_LIFT_CONFIG.Slot0.kD = 0;
    WEST_LIFT_CONFIG.Slot0.kS = 0.25;
    WEST_LIFT_CONFIG.Slot0.kG = 0.2;
    WEST_LIFT_CONFIG.Slot0.StaticFeedforwardSign = StaticFeedforwardSignValue.UseClosedLoopSign;

    WEST_LIFT_CONFIG.Feedback.SensorToMechanismRatio = 1.0 / ((12.0 / 56.0) * (2.256 * Math.PI));

    WEST_LIFT_CONFIG.MotionMagic.MotionMagicCruiseVelocity = 100;
    WEST_LIFT_CONFIG.MotionMagic.MotionMagicAcceleration = 0;
    WEST_LIFT_CONFIG.MotionMagic.MotionMagicExpo_kV = 0.05;
    WEST_LIFT_CONFIG.MotionMagic.MotionMagicExpo_kA = 0.00;
    WEST_LIFT_CONFIG.CurrentLimits.SupplyCurrentLimitEnable = true;
    WEST_LIFT_CONFIG.CurrentLimits.SupplyCurrentLowerLimit = 30;
    WEST_LIFT_CONFIG.CurrentLimits.SupplyCurrentLimit = 60;
    WEST_LIFT_CONFIG.CurrentLimits.SupplyCurrentLowerTime = 1;

    EAST_LIFT_CONFIG.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    EAST_LIFT_CONFIG.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;
    EAST_LIFT_CONFIG.SoftwareLimitSwitch.ForwardSoftLimitEnable = true;
    EAST_LIFT_CONFIG.SoftwareLimitSwitch.ForwardSoftLimitThreshold = Units.Inches.of(80).in(Units.Inches);
    EAST_LIFT_CONFIG.SoftwareLimitSwitch.ReverseSoftLimitEnable = true;
    EAST_LIFT_CONFIG.SoftwareLimitSwitch.ReverseSoftLimitThreshold = Units.Inches.of(0).in(Units.Inches);
    EAST_LIFT_CONFIG.Slot0.GravityType = GravityTypeValue.Elevator_Static;
    EAST_LIFT_CONFIG.Slot0.kP = 1;
    EAST_LIFT_CONFIG.Slot0.kI = 0;
    EAST_LIFT_CONFIG.Slot0.kD = 0;
    EAST_LIFT_CONFIG.Slot0.kS = 0.25;
    EAST_LIFT_CONFIG.Slot0.kG = 0.2;
    EAST_LIFT_CONFIG.Slot0.StaticFeedforwardSign = StaticFeedforwardSignValue.UseClosedLoopSign;

    EAST_LIFT_CONFIG.Feedback.SensorToMechanismRatio = 1.0 / ((12.0 / 56.0) * (2.256 * Math.PI));

    EAST_LIFT_CONFIG.MotionMagic.MotionMagicCruiseVelocity = 100;
    EAST_LIFT_CONFIG.MotionMagic.MotionMagicAcceleration = 0;
    EAST_LIFT_CONFIG.MotionMagic.MotionMagicExpo_kV = 0.05;
    EAST_LIFT_CONFIG.MotionMagic.MotionMagicExpo_kA = 0.00;
    EAST_LIFT_CONFIG.CurrentLimits.SupplyCurrentLimitEnable = true;
    EAST_LIFT_CONFIG.CurrentLimits.SupplyCurrentLowerLimit = 30;
    EAST_LIFT_CONFIG.CurrentLimits.SupplyCurrentLimit = 60;
    EAST_LIFT_CONFIG.CurrentLimits.SupplyCurrentLowerTime = 1;

    INTAKE_PIVOT_CONFIG.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    INTAKE_PIVOT_CONFIG.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
    INTAKE_PIVOT_CONFIG.SoftwareLimitSwitch.ForwardSoftLimitEnable = false;
    INTAKE_PIVOT_CONFIG.SoftwareLimitSwitch.ForwardSoftLimitThreshold = Units.Degrees.of(90).in(Units.Degrees);
    INTAKE_PIVOT_CONFIG.SoftwareLimitSwitch.ReverseSoftLimitEnable = false;
    INTAKE_PIVOT_CONFIG.SoftwareLimitSwitch.ReverseSoftLimitThreshold = Units.Degrees.of(0).in(Units.Degrees);

    INTAKE_PIVOT_CONFIG.Slot0.GravityType = GravityTypeValue.Arm_Cosine;
    INTAKE_PIVOT_CONFIG.Slot0.kP = 50;
    INTAKE_PIVOT_CONFIG.Slot0.kI = 0;
    INTAKE_PIVOT_CONFIG.Slot0.kD = 0;
    INTAKE_PIVOT_CONFIG.Slot0.kS = 0.15;
    INTAKE_PIVOT_CONFIG.Slot0.kG = 0.25;
    INTAKE_PIVOT_CONFIG.Slot0.StaticFeedforwardSign = StaticFeedforwardSignValue.UseClosedLoopSign;

    INTAKE_PIVOT_CONFIG.Slot1.GravityType = GravityTypeValue.Arm_Cosine;
    INTAKE_PIVOT_CONFIG.Slot1.kP = 15;
    INTAKE_PIVOT_CONFIG.Slot1.kI = 0;
    INTAKE_PIVOT_CONFIG.Slot1.kD = 0;
    INTAKE_PIVOT_CONFIG.Slot1.kS = 0.15;
    INTAKE_PIVOT_CONFIG.Slot1.kG = 0.25;
    INTAKE_PIVOT_CONFIG.Slot1.StaticFeedforwardSign = StaticFeedforwardSignValue.UseClosedLoopSign;

    INTAKE_PIVOT_CONFIG.Feedback.SensorToMechanismRatio = 1.0 / ((12.0 / 84.0) * (30.0 / 80.0) * (22.0 / 48.0));
    INTAKE_PIVOT_CONFIG.MotionMagic.MotionMagicCruiseVelocity = 0;
    INTAKE_PIVOT_CONFIG.MotionMagic.MotionMagicAcceleration = 0;
    INTAKE_PIVOT_CONFIG.MotionMagic.MotionMagicExpo_kV = 0;
    INTAKE_PIVOT_CONFIG.MotionMagic.MotionMagicExpo_kA = 0.00;
    INTAKE_PIVOT_CONFIG.CurrentLimits.SupplyCurrentLimitEnable = true;
    INTAKE_PIVOT_CONFIG.CurrentLimits.SupplyCurrentLowerLimit = 30;
    INTAKE_PIVOT_CONFIG.CurrentLimits.SupplyCurrentLimit = 60;
    INTAKE_PIVOT_CONFIG.CurrentLimits.SupplyCurrentLowerTime = 1;
  }
}