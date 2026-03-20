package observerpatternexample.propertychangesupportandlambdas;

import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class TemperatureAlert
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
}
