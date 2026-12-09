package frc.robot.subsystems.shooter;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.shooter.ShooterIO.shooterIOInputs;

public class Shooter extends SubsystemBase {
    public ShooterIO io;
    public shooterIOInputsAutoLogged inputs;

    public Shooter(ShooterIO io) {
        this.io = io;
        inputs = new shooterIOInputsAutoLogged();
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        SmartDashboard.putNumber("Shooter/velocityRads", inputs.velocityRads);
        SmartDashboard.putNumber("Shooter/motorCurrent", inputs.motorCurrent);
        SmartDashboard.putNumber("Shooter/motorVoltage", inputs.motorVoltage);
        SmartDashboard.putNumber("Shooter/setpoint", inputs.setpoint);
    }
    
    public Command setVelocityCommand(double velocityRads) {
        return Commands.run(() -> io.setVelocity(velocityRads), this);
    }
    
    public Command stopCommand() {
        return Commands.run(() -> io.stop(), this);
    }
}
