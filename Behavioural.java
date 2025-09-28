// Observer Pattern Example: Weather Station

import java.util.*;

interface Observer {
    void update(int temperature);
}

class WeatherStation {
    private List<Observer> observers = new ArrayList<>();
    private int temperature;

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void setTemperature(int temp) {
        this.temperature = temp;
        notifyObservers();
    }

    private void notifyObservers() {
        for (Observer obs : observers) {
            obs.update(temperature);
        }
    }
}

class MobileApp implements Observer {
    private String name;
    public MobileApp(String name) { this.name = name; }
    public void update(int temperature) {
        System.out.println(name + " received update: Temperature is now " + temperature + "°C");
    }
}

public class ObserverDemo {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();
        station.addObserver(new MobileApp("WeatherPro"));
        station.addObserver(new MobileApp("MyClimate"));

        station.setTemperature(28);
        station.setTemperature(32);
    }
}