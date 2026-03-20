package observerpatternexample.basicpattern;

import observerpatternexample.basicpattern.observertooling.Subject;
import observerpatternexample.basicpattern.observertooling.SubjectEvent;

import java.util.Random;

public class TemperatureSensor extends Subject
{
    private int temperatureMeasured;
    private final Random random = new Random();

    public void updateMeasurement()
    {
        temperatureMeasured = random.nextInt(70) - 25; // [-25, 35[
        System.out.println("Temperature: " + temperatureMeasured);
        SubjectEvent evt = new SubjectEvent("Temperature", temperatureMeasured);
        notifyListeners(evt);
    }
}
