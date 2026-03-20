package observerpatternexample.testpropchangesub;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RunApp extends Application
{
    @Override
    public void start(Stage stage)
    {
        CurrentConditionsUI root = new CurrentConditionsUI();

        WeatherSensorApp sensor = new WeatherSensorApp();

        startTaskWithSleepTime(sensor::updateTemperature, 1000);
        startTaskWithSleepTime(sensor::updateHumidity, 1500);
        startTaskWithSleepTime(sensor::updateWindSpeed, 1250);
        startTaskWithSleepTime(sensor::updateWindDirection, 3000);

        Scene scene = new Scene(root, 300, 200);

        stage.setTitle("Sensor");
        stage.setScene(scene);
        stage.show();
    }

    private static void startTaskWithSleepTime(Runnable func, int sleepTimeInMs)
    {
        new Thread(() -> {
            while (true)
            {
                func.run();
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
