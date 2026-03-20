package observerpatternexample.originalproblem;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SensorApp extends Application
{
    @Override
    public void start(Stage stage)
    {
        Sensor sensor = new Sensor();

        new Thread(() -> {
            while (true)
            {
                sensor.updateMeasurement();
                sleepOneSecond();
            }
        }).start();

        CurrentConditionsUI root = new CurrentConditionsUI();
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
