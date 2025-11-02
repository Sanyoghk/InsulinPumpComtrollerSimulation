public class InsulinPump implements Injectable {
    private BodyModel body;
    private static InsulinPump _instance = null;

    private InsulinPump(BodyModel body) {
        this.body = body;
    }

    public static InsulinPump createInsulinPump(BodyModel body) {
        if (_instance == null)
        {
            _instance = new InsulinPump(body);
        }
        return _instance;
    }

//    public InsulinPump(BodyModel body) {
//        this.body = body;
//    }

    @Override
    public void deliverBasal(double rate) {
        // Simulate delivery of basal insulin
        body.getInjected(rate / 60.0); // rate is per hour, convert to per minute
    }

    @Override
    public void deliverBolus(double dose) {
        // Simulate bolus insulin delivery
        body.getInjected(dose);
    }
}


//import java.util.ArrayList;
//import java.util.List;
//
//    public class InsulinPump {
//        private double basalRate;  // ед/час- portion per hour
//        private double nightBasalRate;
//        private PIDController controller;
//        private List<BolusEntry> bolusHistory;
//
//        private static InsulinPump _instance = null;
//
//        private InsulinPump() {}
//
//        public static InsulinPump createInsulinPump() {
//            if (_instance == null)
//            {
//                _instance = new InsulinPump();
//            }
//            return _instance;
//        }
//
//        public InsulinPump(double basalRate, double nightBasalRate, PIDController controller) {
//            this.basalRate = basalRate;
//            this.nightBasalRate = nightBasalRate;
//            this.controller = controller;
//            this.bolusHistory = new ArrayList<>();
//        }
//
//        public void deliverBasal(BodyModel model, double minutes, int currentTime) {
//            double glucose = model.getGlucoseLevel();
//            if (glucose > controller.getSetpoint()) {
//                if (currentTime >= 480 && currentTime <= 1080) {
//                    double insulin = (basalRate / 60.0) * minutes;
//                    model.addInsulin(insulin);
////                  System.out.println("Basal insulin: " + insulin);
//                } else {
//                    double insulin = (nightBasalRate / 60.0) * minutes;
//                    model.addInsulin(insulin);
//                }
//            }
//        }
//
//        public void deliverBolus(BodyModel model, double amount, int currentTime) {
//            model.addInsulin(amount);
//            bolusHistory.add(new BolusEntry(currentTime, amount));
//        }
//
//        public void autoAdjust(BodyModel model, int currentTime) {
//            double glucose = model.getGlucoseLevel();
//            double recommended = controller.compute(glucose);
//            if (recommended > 0 && glucose > controller.getSetpoint() + 2) {
//                deliverBolus(model, recommended, currentTime);
//                System.out.printf("Autocorrection-bolus: %.2f units with carbs %.2f mmol/L\n", recommended, glucose);
//            }
//        }
//
//        public double getIOB(int currentTime) {
//            double iob = 0;
//            int duration = 180; // Insulin on board active 3 hours
//
//            for (BolusEntry entry : bolusHistory) {
//                int timePassed = currentTime - entry.time;
//                if (timePassed >= 0 && timePassed <= duration) {
//                    double remaining = 1 - ((double) timePassed / duration);
//                    iob += entry.amount * remaining;
//                }
//            }
//
//            return iob;
//        }
//
//        private static class BolusEntry {
//            int time;
//            double amount;
//
//            BolusEntry(int time, double amount) {
//                this.time = time;
//                this.amount = amount;
//            }
//        }
//    }