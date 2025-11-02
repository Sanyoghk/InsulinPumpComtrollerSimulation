public class StatusReporter implements Visitor {
    @Override
    public void visit(CGMSensor sensor) {
        System.out.printf("CGMSensor: Glucose = %.2f mmol/L\n", sensor.readGlucose());
    }
}