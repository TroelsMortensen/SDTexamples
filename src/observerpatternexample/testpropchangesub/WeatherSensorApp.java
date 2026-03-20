package observerpatternexample.testpropchangesub;

import java.beans.PropertyChangeSupport;
import java.util.Random;

public class WeatherSensorApp
{
    private final Random random = new Random();

    private final PropertyChangeSupport support = new PropertyChangeSupport(this);

    public void updateTemperature()
    {
        int temperature = random.nextInt(70) - 25; // [-25, 35[
        System.out.println("Sensor measured temperature to: " + temperature);
    }

    public void updateHumidity()
    {
        int humidity = random.nextInt(101);
        System.out.println("Sensor measured humidity to: " + humidity);
    }

    public void updateWindSpeed()
    {
        int windSpeed = random.nextInt(40);
        System.out.println("Sensor measured wind speed to: " + windSpeed);
    }

    public void updateWindDirection()
    {
        int windDirection = random.nextInt(360);
        System.out.println("Sensor measured wind directionf to: " + windDirection);
    }
}
