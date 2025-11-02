import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class InsulinPumpController {
    private GlucoseController glucoseController;
    private InsulinPump pump;
    private CGMSensor sensor;
    private BasalScheduler scheduler;
    private List<InsulinPumpController.BolusEntry> boluses = new ArrayList<>();
    private double basalScore;

    public InsulinPumpController(GlucoseController glucoseController, InsulinPump pump, CGMSensor sensor, BasalScheduler scheduler) {
        this.glucoseController = glucoseController;
        this.pump = pump;
        this.sensor = sensor;
        this.scheduler = scheduler;
    }

    public class BolusEntry {
        public final double dose;
        public final int time; // minutes from start of sim

        public BolusEntry(double dose, int time) {
            this.dose = dose;
            this.time = time;
        }
    }

    public double getIOB(int currentTime) {
        double totalIOB = 0.0;
        Iterator<BolusEntry> iterator = boluses.iterator();

        while (iterator.hasNext()) {
            BolusEntry entry = iterator.next();
            int elapsed = currentTime - entry.time;

            if (elapsed >= 360) { // delete more than 6 hours
                iterator.remove();
            } else {
                double decay = 1.0 - (elapsed / 360.0); // linear decrease
                totalIOB += entry.dose * decay;
            }
        }

        return totalIOB;
    }


    public void runControlLoop(int minute) {
        double glucose = sensor.readGlucose();
        // Deliver basal insulin based on schedule
        double basalRate = scheduler.getBasalRate(minute);
        pump.deliverBasal(basalRate);
        basalScore += basalRate;


        glucose = sensor.readGlucose();
        double iob = getIOB(minute);
        double dose = glucoseController.calculateDose(glucose, iob);
        // Deliver bolus if needed
        if (dose > 0.0) {
            pump.deliverBolus(dose);
            boluses.add(new BolusEntry(dose, minute));
            System.out.println("Boluses delivered: " + dose);
        }
    }

    public double getBasalTotal() {
        return basalScore;
    }


}
