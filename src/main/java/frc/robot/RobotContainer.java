// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.shooter.Shooter;
import frc.robot.subsystems.shooter.ShooterIOSim;
import frc.robot.subsystems.shooter.ShooterIOTalonFX;

public class RobotContainer {
  private CommandXboxController xbox = new CommandXboxController(0);
  private Shooter shooter;

  public RobotContainer() {
    if (Robot.isSimulation()) {
      this.shooter = new Shooter(new ShooterIOSim());
    } else {
      this.shooter = new Shooter(new ShooterIOTalonFX());
    }
    configureBindings();
  }

  private void configureBindings() {
    xbox.a().onTrue(shooter.setVelocityCommand(300));
    xbox.b().onTrue(shooter.setVelocityCommand(0));
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
