package smarthome.factory;
import smarthome.core.*;
public interface DeviceFactory {
    Device createLight();
    Device createThermostat();
    Device createCamera();
}