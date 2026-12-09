package frc.robot.subsystems.shooter;

import org.littletonrobotics.junction.AutoLog;



public interface ShooterIO {
    @AutoLog
    public class shooterIOInputs {
        public double velocityRads = 0.0;
        public double motorVoltage = 0.0;
        public double motorCurrent = 0.0;
        public double setpoint = 0.0;
    }

    public default void updateInputs(shooterIOInputs inputs) {}

    public default void setVelocity(double velocityRads) {}

    public default void stop() {}
    
}
