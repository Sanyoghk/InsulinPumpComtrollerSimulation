public class SafetyLimiter {

    private final double minGlucoseLevel = 4.0; // mmol/L
    private final double maxGlucoseLevel = 10.0;  // max bolus dose (units)

    public double filterDose(double glucose, double dose) {
        // Do not deliver insulin if glucose is too low
        if (glucose < minGlucoseLevel) {
            return 0.0;
        }

        // Cap the dose to a maximum safe value
        return Math.min(dose, maxGlucoseLevel);
    }
}