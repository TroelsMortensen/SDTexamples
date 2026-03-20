package observerpatternexample.propertychangesupportandlambdas;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.beans.PropertyChangeListener;

public class RunApp extends Application
{
    @Override
    public void start(Stage stage)
    {
        CurrentConditionsUI ui = new CurrentConditionsUI();
        TemperatureAlert alert = new TemperatureAlert();
        SensorLog log = new SensorLog();

        WeatherSensor sensor = new WeatherSensor();

        sensor.onTemperatureChange.add((data) -> ui.setText(String.valueOf(data)));
        sensor.onTemperatureChange.add((data) -> alert.receiveSensorData(data));
        sensor.onTemperatureChange.add((data) -> log.logTemperature(data));
        sensor.onHumidityChange.add((data) -> log.logHumidity(data));
        sensor.onWindspeedChange.add((data) -> log.logWindSpeed(data));
        sensor.onWinddirectionChange.add(log::logWindDirection);

        startTaskWithSleepTime(sensor::updateTemperature, 1000);
        startTaskWithSleepTime(sensor::updateHumidity, 1500);
        startTaskWithSleepTime(sensor::updateWindSpeed, 1250);
        startTaskWithSleepTime(sensor::updateWindDirection, 3000);

        Scene scene = new Scene(ui, 300, 200);

        stage.setTitle("Sensor");
        stage.setScene(scene);
        stage.show();
    }

    private static void startTaskWithSleepTime(Runnable methodToCall, int sleepTimeInMs)
    {
        new Thread(() -> {
            while (true)
            {
                methodToCall.run();
                sleepFor(sleepTimeInMs);
            }
        }).start();
    }

    private static void sleepFor(int millis)
    {
        try
        {
            Thread.sleep(millis);
        }
        catch (InterruptedException _)
        {
        }
    }
}
