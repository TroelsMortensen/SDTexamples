package observerpatternexample.basicpattern;

import observerpatternexample.basicpattern.observertooling.Listener;
import observerpatternexample.basicpattern.observertooling.SubjectEvent;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class SensorLog implements Listener
{
    private final Path logPath;

    public SensorLog()
    {
        logPath = Paths.get("sensor.log");
        if (!Files.exists(logPath))
        {
            try
            {
                Files.createFile(logPath);
            }
            catch (IOException exception)
            {
                exception.printStackTrace();
            }
        }
    }

    public void log(int measurement)
    {
        String line = "Sensor data received: " + measurement + System.lineSeparator();
        try
        {
            Files.writeString(logPath, line, StandardOpenOption.APPEND);
        }
        catch (IOException exception)
        {
            exception.printStackTrace();
        }
    }

    @Override
    public void notify(SubjectEvent evt)
    {
        switch(evt.name())
        {
            case "Temperature" -> log((int)evt.arg());
            case "WindSpeed" -> logWindSpeed((int)evt.arg());
        }
    }

    private void logWindSpeed(int arg)
    {
        // TODO
    }
}
