package observerpatternexample.poorsolution;

import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class SensorAlert
{
    public void receiveSensorData(int measurement)
    {
        if (measurement >= -20)
        {
            return;
        }

        Platform.runLater(() -> showAlert(measurement));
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
