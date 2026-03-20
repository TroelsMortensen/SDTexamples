package observerpatternexample.lambdasonly;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RunApp extends Application
{
    @Override
    public void start(Stage stage)
    {
        CurrentConditionsUI ui = new CurrentConditionsUI();
        TemperatureAlert alert = new TemperatureAlert();
        SensorLog log = new SensorLog();

        WeatherSensor sensor = new WeatherSensor();

        sensor.addListener("temperature", (evt) -> ui.setText(String.valueOf((int) evt.getNewValue())));
        sensor.addListener("temperature", (evt) -> alert.receiveSensorData((int) evt.getNewValue()));
        sensor.addListener("temperature", (evt) -> log.logTemperature((int) evt.getNewValue()));
        sensor.addListener("humidity", (evt) -> log.logHumidity((int) evt.getNewValue()));
        sensor.addListener("windspeed", (evt) -> log.logWindSpeed((int) evt.getNewValue()));
        sensor.addListener("winddirection", (evt) -> log.logWindDirection((int) evt.getNewValue()));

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
