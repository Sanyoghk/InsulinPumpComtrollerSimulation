public class Main {
    public static void main(String[] args) {
        BodyModel body = new BodyModel(7.0);
        CGMSensor sensor = new CGMSensor(body);
        PIDController pid = new PIDController(1.0, 0.05, 0.1, 6.0);
        SafetyLimiter limiter = new SafetyLimiter();
        GlucoseController glucoseController = new GlucoseController(pid, limiter);
        InsulinPump pump = InsulinPump.createInsulinPump(body);
        BasalScheduler scheduler = new BasalScheduler();
        InsulinPumpController controller = new InsulinPumpController(glucoseController, pump, sensor, scheduler);
        boolean IsHeStillAlive = true;

        // Simulate 24 hours
        for (int minute = 0; minute < 1440; minute++) {

            switch (minute) {
                case 540:
                    body.eat(60);
                    System.out.println("Breakfast, glucose: " + sensor.readGlucose());
                    break;
                    case 780:
                        body.eat(80);
                        System.out.println("Lunch, glucose: " + sensor.readGlucose());
                        break;
                        case 1080:
                            body.eat(70);
                            System.out.println("Dinner, glucose: " + sensor.readGlucose());
                            break;
            }


            // Run control loop
            controller.runControlLoop(minute);

            // Get current insulin activity (IOB)
            double iob = controller.getIOB(minute);


            // Print status every hour
            if (minute % 60 == 0) {
                int hour = minute/60;
                System.out.printf("Time %d:00 Glucose = %.2f mmol/L, IOB = %.2f units\n", hour, sensor.readGlucose(), iob);
            }

//            test for checking limit of glucose level, #IsHeStillAlive?
            if (body.getGlucoseLevel() < 3.0 || body.getGlucoseLevel() > 10.0) {
                IsHeStillAlive = false;
            }
        }

//        testcases: checking that Glucose not drop below and rise higher limit
//        count total basal for one day
        double testBasal = 0.3*6+0.9*6+0.4*6+0.5*6;
        System.out.println(testBasal + " " + controller.getBasalTotal()/60);
        System.out.println("Is experimental still alive? -" + IsHeStillAlive);
    }
}



//        PIDController controller = new PIDController(0.8, 0.01, 0.1, 5.5); // PID с целевым сахаром
//        BodyModel body = new BodyModel(8.5);  // Начальный уровень сахара
//        InsulinPump pump = new InsulinPump(0.6, 0.2, controller); // Базальная = 1 ед/ч

//        for (int minute = 0; minute < 1440; minute++) {
//            if (minute == 540 && Math.random() <= 0.9) {
//                double grams = 60 + Math.random() * 11;
//                body.addCarbs(grams);
//                System.out.printf("Breakfast: %.2fg carbs\n", grams);
//            }
//            if (minute == 780 && Math.random() <= 0.9) {
//                double grams = 80 + Math.random() * 41;
//                body.addCarbs(grams);
//                System.out.printf("Meal: %.2fg carbs\n", grams);
//            }
//            if (minute == 1080 && Math.random() <= 0.9) {
//                double grams = 40 + Math.random() * 31;
//                body.addCarbs(grams);
//                System.out.printf("Dinner: %.2fg carbs\n", grams);
//            }
//
//            // Basal deliver
//            pump.deliverBasal(body, 5, minute);
//
//            // Autocorrection
//            pump.autoAdjust(body, minute);
//
//            // body update is made for natural glucose level correction
//            body.update();
//
//            // report
//            if (minute % 60 == 0) {
//                double glucose = body.getGlucoseLevel();
//                double iob = pump.getIOB(minute);
//                String status;
//
//                if (glucose < 3.9) status = "LowLevelAlert";
//                else if (glucose > 10.0) status = "HighLevelAlert";
//                else status = "NormalLevel";
//
//                System.out.printf("⏱ Time: %d:00 | Glucose: %.2f | IOB: %.2f | %s\n",
//                        (minute / 60), glucose, iob, status);
//            }
//        }