package frc.robot.Subsystems.Climber;

import java.util.List;

import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.revrobotics.spark.SparkAbsoluteEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj.DigitalInput;

public class ClimberRealIO extends Climber {

    private TalonFX climber_motor;
    private SparkMax empty_motor;
    private SparkAbsoluteEncoder encoder;
    private DigitalInput climber_switch;
    
    protected ClimberRealIO() {
        climber_motor = new TalonFX(13, "CANivore");   
        climber_switch = new DigitalInput(3);

        // empty motor do not use outside of encoder
        empty_motor = new SparkMax(13, MotorType.kBrushless);
        encoder = empty_motor.getAbsoluteEncoder();
    }

    public boolean getClimberSwitch() {
        return !climber_switch.get();
    }

    public double getPosition() {
        return encoder.getPosition();
    }

    public double getSpeed() {
        return encoder.getVelocity();
    }

    public double runClimber(double speed) {
        climber_motor.setControl(new VoltageOut(speed));
        return speed;
    }

    public List<TalonFX> getTalons() {
        return List.of(climber_motor);
    }

    @Override
    public void periodic() {
        super.periodic();
    }
    
}
