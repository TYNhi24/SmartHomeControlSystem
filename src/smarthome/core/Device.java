package smarthome.core;

import java.util.ArrayList;
import java.util.List;

public abstract class Device implements Subject{
	private final List<Observer> observers = new ArrayList<>();
    private boolean on;

    @Override
    public void attach(Observer o) { if (o != null && !observers.contains(o)) observers.add(o); }
    @Override
    public void detach(Observer o) { observers.remove(o); }

    @Override
    public void notifyObservers() {
        String status = getStatus();
        for (Observer o : observers) o.update(status);
    }

    public void turnOn()  { on = true;  notifyObservers(); }
    public void turnOff() { on = false; notifyObservers(); }

    public String getStatus() {
        return getClass().getSimpleName() + " is " + (on ? "ON" : "OFF");
    }
}
