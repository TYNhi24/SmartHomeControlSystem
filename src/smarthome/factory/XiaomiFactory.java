package smarthome.factory;
import smarthome.core.*;
public class XiaomiFactory implements DeviceFactory {
	  @Override
	    public Device createLight() {
	        System.out.println("Tạo thiết bị Xiaomi Light");
	        return new Light();
	    }

	    @Override
	    public Device createThermostat() {
	        System.out.println("Tạo thiết bị Xiaomi Thermostat");
	        return new Thermostat();
	    }

	    @Override
	    public Device createCamera() {
	        System.out.println("Tạo thiết bị Xiaomi Camera");
	        return new Camera();
	    }
}