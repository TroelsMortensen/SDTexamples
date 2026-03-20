package observerpatternexample.poorsolution;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SensorApp extends Application
{
    @Override
    public void start(Stage stage)
    {
        CurrentConditionsUI root = new CurrentConditionsUI();
        SensorLog log = new SensorLog();
        SensorAlert alert = new SensorAlert();
        Sensor sensor = new Sensor(root, log, alert);

        new Thread(() -> {
            while (true)
            {
                sensor.updateMeasurement();
                sleepOneSecond();
            }
        }).start();

        Scene scene = new Scene(root, 300, 200);

        stage.setTitle("Sensor");
        stage.setScene(scene);
        stage.show();
    }

    private static void sleepOneSecond()
    {
        try
        {
            Thread.sleep(1000);
        }
        catch (InterruptedException _)
        {
        }
    }
}
