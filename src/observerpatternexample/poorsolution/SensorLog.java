package observerpatternexample.poorsolution;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

@SuppressWarnings("ClassEscapesDefinedScope") public class SensorLog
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
}
