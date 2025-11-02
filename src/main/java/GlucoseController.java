public class GlucoseController {
    private PIDController PID;
    private SafetyLimiter limiter;

    public GlucoseController(PIDController pid, SafetyLimiter limiter) {
        this.PID = pid;
        this.limiter = limiter;
    }

    public double calculateDose(double glucose, double iob) {
        double rawDose = PID.compute(glucose);             // dose calculation
        double adjustedDose = rawDose - iob;               // -active iob
        double safeDose = limiter.filterDose(glucose, adjustedDose); // check limitation
        return Math.max(0, safeDose);                      // no negative
    }
}
