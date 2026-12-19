// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.states.PrepScorings;

import static edu.wpi.first.units.Units.Inches;

import edu.wpi.first.units.Units;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.RobotContainer;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class BasePrepScoring extends Command {
  /** Creates a new BasePrepScoring. */

  Distance elevatorPosition = Inches.zero();
  Angle intakAngle = Units.Degrees.of(0);

  public BasePrepScoring(Distance elevatorPosition, Angle intakAngle) {
    // Use addRequirements() here to declare subsystem dependencies.
    this.elevatorPosition = elevatorPosition;
    this.intakAngle = intakAngle;
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    RobotContainer.positionalInstance.setLiftPosition(elevatorPosition);
    RobotContainer.positionalInstance.setIntakePivotDegrees(intakAngle);
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
