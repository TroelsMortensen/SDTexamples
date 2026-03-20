package observerpatternexample.basicpattern;

import observerpatternexample.basicpattern.observertooling.Subject;

import java.util.Random;

public class WindSpeedSensor extends Subject
{
    private int windSpeedMeasured;
    private final Random random = new Random();

    public void updateMeasurement()
    {
        windSpeedMeasured = random.nextInt(50);
        System.out.println("Wind speed: " + windSpeedMeasured);
//        notifyListeners(windSpeedMeasured);
    }
}
