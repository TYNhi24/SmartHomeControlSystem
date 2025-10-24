package smarthome.core;

public class Thermostat extends Device {
	private int temperature = 25;

    public Thermostat() {
        super();
    }

    // Có thể mở rộng thêm hành vi riêng
    public void increaseTemp() {
        temperature++;
        notifyObservers();
    }

    public void decreaseTemp() {
        temperature--;
        notifyObservers();
    }

    @Override
    public String getStatus() {
        return super.getStatus() + " Nhiệt độ: " + temperature + "°C";
    }
}
