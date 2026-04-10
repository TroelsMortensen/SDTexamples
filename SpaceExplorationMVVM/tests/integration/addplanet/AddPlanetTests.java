package integration.addplanet;

import business.services.PlanetService;
import entities.Planet;
import javafx.application.Platform;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import org.junit.jupiter.api.*;
import persistence.filebased.dao.FilePlanetDAO;
import persistence.filebased.uow.FileUnitOfWork;
import presentation.viewmodels.AddPlanetViewModel;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class AddPlanetTests
{
    private String testDirPath;



    @BeforeEach
    public void setup()
    {
        testDirPath = "test-" + UUID.randomUUID();
    }

    @AfterEach
    public void cleanup() throws IOException
    {
        if (Files.exists(Path.of(testDirPath)))
        {
            // 1. Open a stream of paths in the directory
            try (Stream<Path> files = Files.list(Path.of(testDirPath)))
            {
                // 2. Delete each file
                files.forEach(file -> {
                    try
                    {
                        Files.delete(file);
                    }
                    catch (IOException e)
                    {
                        throw new RuntimeException("Failed to delete file: " + file, e);
                    }
                });
            }

            // 3. Delete the root folder now that it's empty
            Files.delete(Path.of(testDirPath));
        }
        else
        {
            throw new RuntimeException("Did not find path: " + testDirPath);
        }
    }

    @BeforeAll
    static void initToolkit()
    {
        // This starts the JavaFX "engine" so you can use
        // Controllers and UI components in your tests.
        Platform.startup(() -> {
        });
    }

    @Test
    public void shouldAddPlanet_givenValidInput()
    {
        // arrange

        FileUnitOfWork uow= new FileUnitOfWork(testDirPath);
        FilePlanetDAO planetDAO= new FilePlanetDAO(uow);
        PlanetService service= new PlanetService(planetDAO, uow);
        AddPlanetViewModel vm= new AddPlanetViewModel(service);

        // fake properties to simulate controller
        StringProperty nameInput = new SimpleStringProperty("");
        StringProperty climateDescriptionInput = new SimpleStringProperty("");
        StringProperty distanceFromStarAuInput = new SimpleStringProperty("");
        BooleanProperty hasAtmosphereInput = new SimpleBooleanProperty(false);
        BooleanProperty hasLifeInput = new SimpleBooleanProperty(false);
        StringProperty statusMessageInput = new SimpleStringProperty("");

        // binding the VM
        nameInput.bindBidirectional(vm.nameProperty());
        climateDescriptionInput.bindBidirectional(vm.climateDescriptionProperty());
        distanceFromStarAuInput.bindBidirectional(vm.distanceFromStarAuProperty());
        hasAtmosphereInput.bindBidirectional(vm.hasAtmosphereProperty());
        hasLifeInput.bindBidirectional(vm.hasLifeProperty());
        statusMessageInput.bindBidirectional(vm.statusMessageProperty());

        // act
        // add data
        nameInput.set("Planet");
        climateDescriptionInput.set("There is climate");
        distanceFromStarAuInput.set("1.7");
        hasAtmosphereInput.set(true);
        hasLifeInput.set(false);

        // action
        vm.addPlanet();

        String expectedStatusMessage = "Planet submitted: Planet";

        assertEquals("", nameInput.get());
        assertEquals("", climateDescriptionInput.get());
        assertEquals("", distanceFromStarAuInput.get());
        assertFalse(hasAtmosphereInput.get());
        assertFalse(hasLifeInput.get());
        assertEquals(expectedStatusMessage, statusMessageInput.get());

        Planet insertedPlanet = uow.getPlanets().getFirst();
        assertNotNull(insertedPlanet);
        // assert data is correct
    }

}
