package frc.robot.subsystems.shooter;

import org.littletonrobotics.junction.networktables.LoggedNetworkNumber;

import com.ctre.phoenix6.swerve.utility.WheelForceCalculator.Feedforwards;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.controller.SimpleMotorFeedforward;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.simulation.FlywheelSim;

public class ShooterIOSim implements ShooterIO{
    double setpoint = 0.0;
    double appliedVolts = 0.0;

    
    private final FlywheelSim sim;
    private final SimpleMotorFeedforward feedforward = new SimpleMotorFeedforward(0.0, ShooterConstants.kV, 0.0);
    private final PIDController controller;



    public ShooterIOSim() {
        sim = new FlywheelSim(LinearSystemId.createFlywheelSystem(DCMotor.getKrakenX60(1), ShooterConstants.momentOfInertia, ShooterConstants.gearing), DCMotor.getKrakenX60(1));

        controller = new PIDController(ShooterConstants.kP, ShooterConstants.kI, ShooterConstants.kD);
    }

    @Override
    public void updateInputs(shooterIOInputs inputs) {
        sim.update(0.02);
        appliedVolts = MathUtil.clamp(controller.calculate(sim.getAngularVelocityRadPerSec(), setpoint) + feedforward.calculate(setpoint), -12.0, 12.0);
        inputs.velocityRads = sim.getAngularVelocityRadPerSec();
        inputs.motorVoltage = sim.getInputVoltage();
        inputs.motorCurrent = sim.getCurrentDrawAmps();
        inputs.setpoint = setpoint;

        sim.setInputVoltage(appliedVolts);
    }
    
    @Override
    public void setVelocity(double velocityRads){
        this.setpoint = velocityRads;
    }

    @Override
    public void stop() {
        this.setpoint = 0.0;
    }

}