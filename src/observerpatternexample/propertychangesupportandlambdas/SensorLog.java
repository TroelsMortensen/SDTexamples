package observerpatternexample.propertychangesupportandlambdas;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class SensorLog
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

    public void logTemperature(int temperature)
    {
        String line = "Temperature measured: " + temperature + System.lineSeparator();
        logInfo(line);
    }

    public void logHumidity(int humidity)
    {
        String line = "Humidity measured: " + humidity + System.lineSeparator();
        logInfo(line);
    }

    public void logWindSpeed(int windSpeed)
    {
        String line = "Wind speed measured: " + windSpeed + System.lineSeparator();
        logInfo(line);
    }

    public void logWindDirection(int windDirection)
    {
        String line = "Wind direction measured: " + windDirection + System.lineSeparator();
        logInfo(line);
    }

    private void logInfo(String line)
    {
        try
        {
            Files.writeString(logPath, line, StandardOpenOption.APPEND);
        }
        catch (IOException _)
        {
        }
    }
}
