package smarthome.factory;
import smarthome.core.*;
public class PhilipsFactory implements DeviceFactory {
    @Override 
    public Device createLight(){ 
    	return new Light(); 
    }
    @Override 
    public Device createThermostat()
    { 
    	return new Thermostat(); 
    }
    @Override 
    public Device createCamera()
    { 
    	return new Camera();
    }
}
