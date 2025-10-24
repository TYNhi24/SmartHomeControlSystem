package smarthome.app;

import smarthome.core.Dashboard;
import smarthome.core.Device;
import smarthome.core.DeviceType;
import smarthome.core.SmartHomeHub;
import smarthome.factory.PhilipsFactory;
import smarthome.factory.ToshibaFactory;
import smarthome.factory.XiaomiFactory;

public class MainApp {

	public static void main(String[] args) {
		// Singleton check 
        SmartHomeHub hub1 = SmartHomeHub.getInstance();
        SmartHomeHub hub2 = SmartHomeHub.getInstance();
        if (hub1 == hub2)
            System.out.println("SmartHomeHub là Singleton");
        else
            System.out.println("SmartHomeHub không là Singleton");

        System.out.println("hub1: " + hub1);
        System.out.println("hub2: " + hub2);

        // Abstract Factory
        SmartHomeHub hub = SmartHomeHub.getInstance();

        hub.registerFactory("philips", new PhilipsFactory());
        hub.registerFactory("xiaomi", new XiaomiFactory());
        hub.registerFactory("toshiba", new ToshibaFactory()); 

        // Observer setup
        Dashboard dash = new Dashboard("A1");

        Device light = hub.createDevice(DeviceType.LIGHT, "philips");
        Device cam   = hub.createDevice(DeviceType.CAMERA, "xiaomi");
        Device thermo = hub.createDevice(DeviceType.THERMOSTAT, "toshiba");

        light.attach(dash);
        cam.attach(dash);
        thermo.attach(dash);

        light.turnOn();
        cam.turnOff();
        thermo.turnOn();
	}
}
