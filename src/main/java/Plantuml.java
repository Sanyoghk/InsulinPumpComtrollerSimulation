public class Plantuml {
//    @startuml
//' Interfaces
//    interface Injectable {
//        public void inject(double units);
//    }
//
//    interface SensorReadable {
//        public double readGlucose();
//    }
//
//    interface Visitable {
//        public void accept(ComponentVisitor visitor);
//    }
//
//' Core Components
//    class InsulinPumpController {
//        GlucoseController glucoseController
//        InsulinPump pump
//        CGMSensor sensor
//        BasalScheduler scheduler
//        public void runControlLoop();
//    }
//
//    class GlucoseController {
//        PIDController pid
//        SafetyLimiter safetyLimiter
//        public double calculateDose(double glucose, double iob);
//    }
//
//    class PIDController {
//        public double compute(double kp, double ki, double kd, double setpoint);
//        public void reset();
//    }
//
//    class SafetyLimiter {
//        public double filterDose(double glucose, double dose);
//    }
//
//    class BasalScheduler {
//        public double getBasalRate(int minute);
//    }
//
//' Devices & Physiology
//    class InsulinPump <<singleton>> {
//        public void deliverBasal();
//        public void deliverBolus();
//        public void autoAdjust();
//        public void accept(ComponentVisitor visitor);
//    }
//
//    class CGMSensor {
//        public double readGlucose();
//        public void accept(ComponentVisitor visitor);
//    }
//
//    class GlucoseModel {
//        public double getGlucoseLevel();
//        public void update();
//        public void accept(ComponentVisitor visitor);
//    }
//
//' Visitor
//    interface ComponentVisitor {
//        public void visit(InsulinPump pump);
//        public void visit(CGMSensor sensor);
//        public void visit(GlucoseModel model);
//    }
//
//    class StatusReporter {
//        public void visit(InsulinPump pump);
//        public void visit(CGMSensor sensor);
//        public void visit(GlucoseModel model);
//    }
//
//    enum Modes
//    {
//        Day,
//        Night,
//        Hyperglycemia,
//        Hypoglycemia,
//        Sport
//    }
//
//' Relationships
//    Modes ..> InsulinPump
//    Modes ..> InsulinPumpController
//    Modes ..> PIDController
//    InsulinPumpController --> GlucoseController
//    InsulinPumpController --> InsulinPump
//    InsulinPumpController --> CGMSensor
//    InsulinPumpController --> BasalScheduler
//    GlucoseController --> PIDController
//    GlucoseController --> SafetyLimiter
//    InsulinPump --> Injectable
//    InsulinPump --> Visitable
//    CGMSensor --> SensorReadable
//    CGMSensor --> Visitable
//    GlucoseModel ..|> Visitable
//    StatusReporter --> ComponentVisitor
//    InsulinPump ..|> GlucoseModel : affects
//    CGMSensor ..|> GlucoseModel : reads from
//    @enduml
}
