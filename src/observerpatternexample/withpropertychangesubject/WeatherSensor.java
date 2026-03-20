package observerpatternexample.withpropertychangesubject;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@SuppressWarnings("MismatchedQueryAndUpdateOfCollection") public class WeatherSensor
{

    private final Random random = new Random();
    private final PropertyChangeSupport support = new PropertyChangeSupport(this);

    public void addListener(String evtName, PropertyChangeListener listener)
    {
        support.addPropertyChangeListener(evtName, listener);
    }

    public void addListener(PropertyChangeListener listener)
    {
        support.addPropertyChangeListener(listener);
    }

    public void removeListener(String evtName, PropertyChangeListener listener)
    {
        support.removePropertyChangeListener(evtName, listener);
    }

    public void removeListener(PropertyChangeListener listener)
    {
        support.removePropertyChangeListener(listener);
    }

    public void updateTemperature()
    {
        int temperature = random.nextInt(70) - 25; // [-25, 35[
        System.out.println("Sensor measured temperature to: " + temperature);
        support.firePropertyChange("temperature", null, temperature);
    }

    public void updateHumidity()
    {
        int humidity = random.nextInt(101);
        System.out.println("Sensor measured humidity to: " + humidity);
        support.firePropertyChange("humidity", null, humidity);
    }

    public void updateWindSpeed()
    {
        int windSpeed = random.nextInt(40);
        System.out.println("Sensor measured wind speed to: " + windSpeed);
        support.firePropertyChange("windspeed", null, windSpeed);
    }

    public void updateWindDirection()
    {
        int windDirection = random.nextInt(360);
        System.out.println("Sensor measured wind direction to: " + windDirection);
        support.firePropertyChange("winddirection", null, windDirection);
    }
}
