# Rules and Standards

## Overview

In **Quantum Spirit 33472** (not paid in the FIRST system, btw...) we follow a set of standards when naming motors and servos.

## Naming Convention

The naming scheme uses the simple pattern:

```
COMPONENT_FUNCTION
```

The only exception is for very basic things like the movement motors, which are named with `R` and `L` instead.

### Examples

- `MOTOR_R` — right movement motor
- `MOTOR_L` — left movement motor
- `MOTOR_LAUNCH` — main ball-throwing (launch) motor

### Multiple Motors of the Same Type

If a system requires more than one identical motor, the additional motors are named with a number suffix:

- `MOTOR_LAUNCH2` — secondary launch motor
- `MOTOR_R2` — secondary right motor

This makes it easy for other programmers to immediately spot which motor is the main one and which is secondary.

## Reserved Names

The following names are already reserved and must not be reused for other purposes:

| Name | Description |
|------|-------------|
| `MOTOR_R` | Main right motor that allows the robot to move |
| `MOTOR_L` | Main left motor that allows the robot to move |
| `MOTOR_LAUNCH` | Main motor for the ball-throwing system |