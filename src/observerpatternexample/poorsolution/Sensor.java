package observerpatternexample.poorsolution;

import java.util.Random;

public class Sensor
{
    private int measurement;
    private final Random random = new Random();

    private final CurrentConditionsUI ui;
    private final SensorLog sensorLog;
    private final SensorAlert alert;

    public Sensor(CurrentConditionsUI ui, SensorLog log, SensorAlert alert)
    {
        this.ui = ui;
        this.sensorLog = log;
        this.alert = alert;
    }

    public void updateMeasurement()
    {
        measurement = random.nextInt(70) - 25; // [-25, 35[
        System.out.println("Sensor measurement set to: " + measurement);
        ui.setText(String.valueOf(measurement));
        sensorLog.log(measurement);
        alert.receiveSensorData(measurement);
    }
}
