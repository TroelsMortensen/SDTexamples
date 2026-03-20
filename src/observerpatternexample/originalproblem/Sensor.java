package observerpatternexample.originalproblem;

import java.util.Random;

public class Sensor
{
    private int measurement;
    private final Random random = new Random();

    public void updateMeasurement()
    {
        measurement = random.nextInt(70) - 25; // [-25, 35[
        System.out.println("Sensor measurement set to: " + measurement);
    }
}
