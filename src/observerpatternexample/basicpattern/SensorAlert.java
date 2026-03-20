package observerpatternexample.basicpattern;

import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import observerpatternexample.basicpattern.observertooling.Listener;
import observerpatternexample.basicpattern.observertooling.SubjectEvent;

public class SensorAlert implements Listener
{
    public void receiveSensorData(int temperature)
    {
        if (temperature < -20)
        {
            Platform.runLater(
                () -> showAlert(temperature)
            );
        }
    }

    private static void showAlert(int measurement)
    {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle("Sensor Alert");
        alert.setHeaderText("Extreme Temperature");
        alert.setContentText("Sensor data received: " + measurement);
        alert.show();
    }

    @Override
    public void notify(SubjectEvent evt)
    {
        if(evt.name().equals("Temperature"))
        {
            int i = (int) evt.arg();
            receiveSensorData(i);
        }
    }
}
