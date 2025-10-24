package smarthome.core;
import smarthome.factory.DeviceFactory;
import java.util.HashMap;
import java.util.Map;
public class SmartHomeHub {
	private static SmartHomeHub instance;
    private final Map<String, DeviceFactory> factories = new HashMap<>();

    private SmartHomeHub() {}

    public static synchronized SmartHomeHub getInstance() {// Phương thức truy cập duy nhất
        if (instance == null) 
        	instance = new SmartHomeHub();
        return instance;
    }

    public void registerFactory(String brand, DeviceFactory f) {
        factories.put(brand.toLowerCase(), f);
    }

    public Device createDevice(DeviceType type, String brand) {
        DeviceFactory f = factories.get(brand.toLowerCase());
        if (f == null) throw new IllegalArgumentException("No factory for brand: " + brand);
        return switch (type) {
            case LIGHT -> f.createLight();
            case THERMOSTAT -> f.createThermostat();
            case CAMERA -> f.createCamera();
        };
    }
}
