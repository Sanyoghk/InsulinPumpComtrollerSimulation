import java.util.HashMap;
import java.util.Map;

public class BasalScheduler {
    private Map<Integer, Double> hourlyRates;

    public BasalScheduler() {
        hourlyRates = new HashMap<>();
        // Example: define a basic basal profile
        for (int hour = 0; hour < 24; hour++) {
            if (hour >= 0 && hour < 6) {
                hourlyRates.put(hour, 0.3); // Night
            } else if (hour >= 6 && hour < 12) {
                hourlyRates.put(hour, 0.4); // Morning
            } else if (hour >= 12 && hour < 18) {
                hourlyRates.put(hour, 0.9); // Afternoon
            } else {
                hourlyRates.put(hour, 0.5); // Evening
            }
        }
    }


    public double getBasalRate(int minute) {
        int hour = minute / 60;
        return hourlyRates.getOrDefault(hour, 0.8);
    }
}
