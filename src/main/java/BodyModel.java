//simulation of body
public class BodyModel {
    private double glucoseLevel;

    public BodyModel(double initialGlucose) {
        this.glucoseLevel = initialGlucose;
    }

    public double getGlucoseLevel() {
        return glucoseLevel;
    }

    public void eat(double carbs) {
        glucoseLevel += carbs * 0.1;    // 1g carbs raises ~0.1 mmol/L
    }

    public void getInjected (double insulin) {
        glucoseLevel -= insulin * 0.8;  // 1 unit lowers ~0.8 mmol/L
    }
}


//public class BodyModel {
//    private double glucoseLevel;  // in mmol/L
//
//    public BodyModel(double initialLevel) {
//        this.glucoseLevel = initialLevel;
//    }
//
//    public void addCarbs(double grams) {
//        // Increasing carbs level due required action
//        glucoseLevel += grams * 0.1;  // 10 g -> +1.0 mmol/L
//    }
//
//    public void addInsulin(double units) {
//        // Insulin decreasing glucose level
//        glucoseLevel -= units * 0.8;  // 1 units -> -0.8 mmol/L
//        if (glucoseLevel < 0) glucoseLevel = 0;
//    }
//
//    public void naturalDecay() {
//        // Glucose drop by itself
//        glucoseLevel -= 0.01;
//        if (glucoseLevel < 0) glucoseLevel = 0;
//    }
//
//    public void update() {
//        naturalDecay();
//    }
//
//    public double getGlucoseLevel() {
//        return glucoseLevel;
//    }
//}