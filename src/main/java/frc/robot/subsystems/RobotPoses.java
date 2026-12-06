// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.geometry.Transform3d;
import edu.wpi.first.math.geometry.Translation3d;
import edu.wpi.first.units.Units;
import edu.wpi.first.wpilibj.smartdashboard.Field2d;
import edu.wpi.first.wpilibj.smartdashboard.FieldObject2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotContainer;

@Logged
public class RobotPoses extends SubsystemBase {
  /** Creates a new RobotPoses. */
  Field2d field2d = new Field2d();
  FieldObject2d robotObject = field2d.getObject("Robot");

  Pose3d modelDrivetrain = Pose3d.kZero;
  Pose3d model0ElevatorBaseStage = Pose3d.kZero; // linear movement
  Pose3d model1ElevatorFirstStage = Pose3d.kZero; // linear movement
  Pose3d model2ElevatorCarriage = Pose3d.kZero; // linear movement
  Pose3d model3Intake = Pose3d.kZero; // moves with elevator
  Pose3d model4BuddyClimbForks = Pose3d.kZero; // pivot

  Translation3d buddyClimbForksPivotPoint = new Translation3d(0, 0, 0);
  Translation3d intakePivotPoint = new Translation3d(0, 0, 0);

  Transform3d elevatorFirstStageTransform3d;
  Transform3d elevatorCarriageTransform3d;
  Rotation3d buddyClimbRotation3d;
  Rotation3d intakeRotation3d;

  public RobotPoses() {
    SmartDashboard.putData("Field", field2d);
  }

  @Override
  public void periodic() {
    elevatorFirstStageTransform3d = new Transform3d(
        Units.Inches.of(0),
        Units.Inches.of(0),
        RobotContainer.positionalInstance.getLiftPosition(),
        Rotation3d.kZero);
    elevatorCarriageTransform3d = new Transform3d(
        Units.Inches.of(0),
        Units.Inches.of(0),
        RobotContainer.positionalInstance.getLiftPosition().times(2),
        Rotation3d.kZero);
    buddyClimbRotation3d = new Rotation3d(
        Units.Degrees.of(0),
        RobotContainer.positionalInstance.getForkliftPivotDegrees(),
        Units.Degrees.of(0));
    intakeRotation3d = new Rotation3d(
        Units.Degrees.of(0),
        RobotContainer.positionalInstance.getIntakePivotDegrees(),
        Units.Degrees.of(0));

    robotObject.setPose(RobotContainer.drivetrainInstance.getPose());
    // This method will be called once per scheduler run

    // Robot Positions
    modelDrivetrain = new Pose3d(RobotContainer.drivetrainInstance.getPose());
    model0ElevatorBaseStage = Pose3d.kZero;
    model1ElevatorFirstStage = Pose3d.kZero.transformBy(elevatorFirstStageTransform3d);
    model2ElevatorCarriage = Pose3d.kZero.transformBy(elevatorCarriageTransform3d);
    model3Intake = model2ElevatorCarriage.rotateAround(
        intakePivotPoint.plus(model2ElevatorCarriage.getTranslation()),
        intakeRotation3d);
    model4BuddyClimbForks = Pose3d.kZero.rotateAround(buddyClimbForksPivotPoint, buddyClimbRotation3d);
  }
}
