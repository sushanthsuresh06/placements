abstract class SmartDevice {
    private final String deviceId;
    private boolean on;
    SmartDevice(String deviceId) { this.deviceId = deviceId; }
    abstract void performOnBehaviour();
    final void switchOn() { on = true; System.out.print(deviceId + ": "); performOnBehaviour(); }
    final void switchOff() { on = false; System.out.println(deviceId + ": Device switched OFF."); }
    final boolean isOn() { return on; }
}
class Light extends SmartDevice {
    Light(String id) { super(id); }
    @Override void performOnBehaviour() { System.out.println("Light is illuminating."); }
}
class Fan extends SmartDevice {
    Fan(String id) { super(id); }
    @Override void performOnBehaviour() { System.out.println("Fan is rotating."); }
}
class AirConditioner extends SmartDevice {
    AirConditioner(String id) { super(id); }
    @Override void performOnBehaviour() { System.out.println("Air conditioner is cooling."); }
}
public class Q7_SmartHomeAutomation {
    public static void main(String[] args) {
        SmartDevice[] devices = { new Light("L01"), new Fan("F01"), new AirConditioner("AC01") };
        for (SmartDevice d : devices) { d.switchOn(); d.switchOff(); }
    }
}