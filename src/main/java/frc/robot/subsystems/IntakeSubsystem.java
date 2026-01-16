// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeSubsystem extends SubsystemBase {
  /** Creates a new IntakeSubsystem. */
  TalonFX m_intakeMotorOne;
  TalonFX m_intakeMotorTwo;
  Joystick leftJoystick = new Joystick(0);
  Boolean isThrottleControl = false;
  public IntakeSubsystem() {
    m_intakeMotorOne = new TalonFX(14);
    m_intakeMotorTwo = new TalonFX(20);
    m_intakeMotorOne.setInverted(false);
    m_intakeMotorTwo.setInverted(false);


  }

  public void incMotorPower(){
    m_intakeMotorOne.setVoltage(m_intakeMotorOne.getMotorVoltage().getValueAsDouble()+0.03*12);
    m_intakeMotorTwo.setVoltage(m_intakeMotorTwo.getMotorVoltage().getValueAsDouble()+0.03 * 12);
  }
  public void decreaseMotorPower(){
    m_intakeMotorOne.setVoltage(m_intakeMotorOne.getMotorVoltage().getValueAsDouble()-0.036*12);
    m_intakeMotorTwo.setVoltage(m_intakeMotorTwo.getMotorVoltage().getValueAsDouble()-0.036 * 12);
  }

  public void setMotorPowerThrottle(){
    m_intakeMotorOne.setVoltage(leftJoystick.getThrottle()*8);
    m_intakeMotorOne.setVoltage(leftJoystick.getThrottle()*8);

  }

  public void zeroMotorPower(){
    m_intakeMotorOne.setVoltage(0);
    m_intakeMotorTwo.setVoltage(0);

  }

  public void setIsThrottle(boolean setIsThrottleControl){
    isThrottleControl = setIsThrottleControl;
  }

  @Override
  public void periodic() {

    if(isThrottleControl){
      setMotorPowerThrottle();
    }
    SmartDashboard.putNumber("motorOneVoltage", m_intakeMotorOne.getMotorVoltage().getValueAsDouble());
    SmartDashboard.putNumber("motorTwoVoltage", m_intakeMotorTwo.getMotorVoltage().getValueAsDouble());
    SmartDashboard.putBoolean("isThrottleControl", isThrottleControl);

    // This method will be called once per scheduler run
  }
}
