package observerpatternexample.propertychangesupportandlambdas;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

public class WeatherSensor
{

    private final Random random = new Random();
    public final List<Consumer<Integer>> onTemperatureChange = new ArrayList();
    public final List<Consumer<Integer>> onHumidityChange = new ArrayList();
    public final List<Consumer<Integer>> onWindspeedChange = new ArrayList();
    public final List<Consumer<Integer>> onWinddirectionChange = new ArrayList();
    // new event... new list..

    public void updateTemperature()
    {
        int temperature = random.nextInt(70) - 25; // [-25, 35[
        System.out.println("Sensor measured temperature to: " + temperature);
        onTemperatureChange.forEach(listener -> listener.accept(temperature));
    }

    public void updateHumidity()
    {
        int humidity = random.nextInt(101);
        System.out.println("Sensor measured humidity to: " + humidity);
        onHumidityChange.forEach(listener -> listener.accept(humidity));
    }

    public void updateWindSpeed()
    {
        int windSpeed = random.nextInt(40);
        System.out.println("Sensor measured wind speed to: " + windSpeed);
        onWindspeedChange.forEach(listener -> listener.accept(windSpeed));
    }

    public void updateWindDirection()
    {
        int windDirection = random.nextInt(360);
        System.out.println("Sensor measured wind direction to: " + windDirection);
        onWinddirectionChange.forEach(listener -> listener.accept(windDirection));
    }
}
