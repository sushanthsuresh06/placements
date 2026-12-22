abstract class RobotModule {
    private final String moduleId;
    private boolean initialized;
    RobotModule(String moduleId) { this.moduleId = moduleId; }
    final void initialize() { initialized = true; System.out.println(moduleId + " initialized."); }
    abstract void executeOperation();
    final void execute() {
        if (!initialized) { System.out.println(moduleId + " must be initialized first."); return; }
        executeOperation();
    }
}
class NavigationModule extends RobotModule {
    NavigationModule(String id) { super(id); }
    @Override void executeOperation() { System.out.println("Navigation module: planning and following route."); }
}
class ObjectDetectionModule extends RobotModule {
    ObjectDetectionModule(String id) { super(id); }
    @Override void executeOperation() { System.out.println("Object detection module: detecting objects."); }
}
class ObstacleAvoidanceModule extends RobotModule {
    ObstacleAvoidanceModule(String id) { super(id); }
    @Override void executeOperation() { System.out.println("Obstacle avoidance module: avoiding obstacles."); }
}
public class Q10_AutonomousRobotControlSystem {
    public static void main(String[] args) {
        RobotModule[] modules = { new NavigationModule("NAV01"),
            new ObjectDetectionModule("DET01"), new ObstacleAvoidanceModule("OBS01") };
        for (RobotModule m : modules) { m.initialize(); m.execute(); }
    }
}