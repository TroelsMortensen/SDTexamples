package persistence.filebased.uow;

import entities.Explorer;
import entities.Planet;
import persistence.filebased.psvutility.PSVConverter;
import persistence.interfaces.UnitOfWork;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FileUnitOfWork implements UnitOfWork
{
    private static final String PLANETS_FILE_NAME = "planets.txt";
    private static final String EXPLORERS_FILE_NAME = "explorers.txt";
    private static final Object FILE_WRITE_LOCK = new Object();

    private final String directoryPath;
    private List<Planet> planets;
    private List<Explorer> explorers;

    public FileUnitOfWork(String directoryPath)
    {
        if (!directoryPath.endsWith("/"))
        {
            directoryPath = directoryPath + "/";
        }
        this.directoryPath = directoryPath;
        ensureFilesExist(getPlanetsFilePath(), getExplorersFilePath());
    }

    @Override
    public void beginTransaction()
    {
        clearCache();
    }

    @Override
    public void commit()
    {
        synchronized (FILE_WRITE_LOCK)
        {
            writeAllLines(getPlanetsFilePath(),
                getPlanets().stream().map(PSVConverter::toPSV).collect(Collectors.toList()));
            writeAllLines(getExplorersFilePath(),
                getExplorers().stream().map(PSVConverter::toPSV).collect(Collectors.toList()));
            clearCache();
        }
    }

    @Override
    public void rollback()
    {
        clearCache();
    }

    public List<Planet> getPlanets()
    {
        if (planets == null)
        {
            planets = loadPlanetsFromFile();
        }
        return planets;
    }

    public List<Explorer> getExplorers()
    {
        if (explorers == null)
        {
            explorers = loadExplorersFromFile();
        }
        return explorers;
    }

    private List<Planet> loadPlanetsFromFile()
    {
        List<String> lines = readAllLines(getPlanetsFilePath());
        List<Planet> result = new ArrayList<>();

        for (String line : lines)
        {
            if (!line.trim().isEmpty())
            {
                result.add(PSVConverter.planetFromPSV(line));
            }
        }

        return result;
    }

    private List<Explorer> loadExplorersFromFile()
    {
        List<String> lines = readAllLines(getExplorersFilePath());
        List<Explorer> result = new ArrayList<>();

        for (String line : lines)
        {
            if (!line.trim().isEmpty())
            {
                result.add(PSVConverter.explorerFromPSV(line));
            }
        }

        return result;
    }

    private List<String> readAllLines(String filePath)
    {
        try
        {
            return Files.readAllLines(Paths.get(filePath));
        }
        catch (IOException e)
        {
            throw new RuntimeException("Failed to read from file: " + filePath, e);
        }
    }

    private void writeAllLines(String filePath, List<String> lines)
    {
        try
        {
            Files.write(Paths.get(filePath), lines);
        }
        catch (IOException e)
        {
            throw new RuntimeException("Failed to write to file: " + filePath, e);
        }
    }

    private void clearCache()
    {
        planets = null;
        explorers = null;
    }

    private void ensureFileExists(String filePath)
    {
        try
        {
            Path path = Paths.get(filePath);
            if (!Files.exists(path))
            {
                Path parent = path.getParent();
                if (parent != null)
                {
                    Files.createDirectories(parent);
                }
                Files.createFile(path);
            }
        }
        catch (IOException e)
        {
            throw new RuntimeException("Failed to create file: " + filePath, e);
        }
    }

    private void ensureFilesExist(String... filePaths)
    {
        for (String filePath : filePaths)
        {
            ensureFileExists(filePath);
        }
    }

    private String getPlanetsFilePath()
    {
        return directoryPath + PLANETS_FILE_NAME;
    }

    private String getExplorersFilePath()
    {
        return directoryPath + EXPLORERS_FILE_NAME;
    }
}
