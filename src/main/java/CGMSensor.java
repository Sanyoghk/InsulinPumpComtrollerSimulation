public class CGMSensor implements SensorReadable {
    private BodyModel model;

    public CGMSensor(BodyModel model) {
        this.model = model;
    }

    @Override
    public double readGlucose() {
        return model.getGlucoseLevel();
    }
}

//public class CGMSensor {
//    public double readGlucose(BodyModel model){
//        return model.getGlucoseLevel();
//    }
//}