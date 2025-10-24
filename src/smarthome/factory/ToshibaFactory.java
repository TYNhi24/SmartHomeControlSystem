package smarthome.factory;

import smarthome.core.*;

public class ToshibaFactory implements DeviceFactory {

    @Override
    public Device createLight() {
        System.out.println("Tạo thiết bị Toshiba Light");
        return new Light();
    }

    @Override
    public Device createThermostat() {
        System.out.println("Tạo thiết bị Toshiba Thermostat");
        return new Thermostat();
    }

    @Override
    public Device createCamera() {
        System.out.println("Tạo thiết bị Toshiba Camera");
        return new Camera();
    }
}
