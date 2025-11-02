public class PIDController {
    private double kp, ki, kd;
    private double setpoint;
    private double integral = 0.0;
    private double previousError = 0.0;

    public PIDController(double kp, double ki, double kd, double setpoint) {
        this.kp = kp;
        this.ki = ki;
        this.kd = kd;
        this.setpoint = setpoint;
    }

    public double compute(double glucose) {
        double error = glucose - setpoint;
        double derivative = error - previousError;

        if (error > previousError && error > 0.2) {
            integral += error;
            previousError = error;

            return kp * error + ki * integral + kd * derivative;
        } else if (error < 0) {
            return 0;
        } else {
            previousError = error;
            integral -= derivative;
            return 0;
        }
    }

    public void reset() {
        integral = 0.0;
        previousError = 0.0;
    }

    public void setSetpoint(double setpoint) {
        this.setpoint = setpoint;
    }
}



//public class PIDController {
//        private double kp;          // Proportional coefficient
//        private double ki;          // Integral coefficient
//        private double kd;          // Differential coefficient
//        private double setpoint;    // Glucose setpoint
//        private double integral;    // Sum of error
//        private double previousError;
//
//        public PIDController(double kp, double ki, double kd, double setpoint) {
//            this.kp = kp;
//            this.ki = ki;
//            this.kd = kd;
//            this.setpoint = setpoint;
//            this.integral = 0;
//            this.previousError = 0;
//        }
//
//        public double compute(double glucoseLevel) {
//            // calculating error
//            double error = glucoseLevel - setpoint;
//                // limit of error
//                if (error > 0.2) {
//                    integral += error;
//                    integral = Math.max(-100, Math.min(100, integral));
//                } else {
//                    integral = 0;
//                }
//
//                double derivative = previousError - error;
//                previousError = error;
//
//                double output = kp * error + ki * integral + kd * derivative;
//
//            return Math.max(0, output);
//        }
//
//        // Set new point
//        public void setSetpoint(double setpoint) {
//            this.setpoint = setpoint;
//        }
//
//        // making reset of PIDController data
//        public void reset() {
//            integral = 0;
//            previousError = 0;
//        }
//
//        public double getSetpoint() {
//            return setpoint;
//        }
//}
