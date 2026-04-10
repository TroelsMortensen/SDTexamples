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

public class AddPlanetUseCaseTests
{
    String testDirPath;

    FileUnitOfWork uow;
    FilePlanetDAO planetDAO;
    PlanetService service;
    AddPlanetViewModel vm;

    StringProperty nameInput;
    StringProperty climateDescriptionInput;
    StringProperty distanceFromStarAuInput;
    BooleanProperty hasAtmosphereInput;
    BooleanProperty hasLifeInput;
    StringProperty statusMessageInput;

    @BeforeEach
    public void setup()
    {
        testDirPath = "test-" + UUID.randomUUID();

        uow = new FileUnitOfWork(testDirPath);
        // arrange
        planetDAO = new FilePlanetDAO(uow);
        service = new PlanetService(planetDAO, uow);
        vm = new AddPlanetViewModel(service);

        nameInput = new SimpleStringProperty("");
        climateDescriptionInput = new SimpleStringProperty("");
        distanceFromStarAuInput = new SimpleStringProperty("");
        hasAtmosphereInput = new SimpleBooleanProperty(false);
        hasLifeInput = new SimpleBooleanProperty(false);
        statusMessageInput = new SimpleStringProperty("");

        // binding the VM
        nameInput.bindBidirectional(vm.nameProperty());
        climateDescriptionInput.bindBidirectional(vm.climateDescriptionProperty());
        distanceFromStarAuInput.bindBidirectional(vm.distanceFromStarAuProperty());
        hasAtmosphereInput.bindBidirectional(vm.hasAtmosphereProperty());
        hasLifeInput.bindBidirectional(vm.hasLifeProperty());
        statusMessageInput.bindBidirectional(vm.statusMessageProperty());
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

    @Nested class GivenValidInput
    {

        @BeforeEach
        public void setupProperties()
        {
            // act
            // add data
            nameInput.set("Planet");
            climateDescriptionInput.set("There is climate");
            distanceFromStarAuInput.set("1.7");
            hasAtmosphereInput.set(true);
            hasLifeInput.set(false);

            // action
            vm.addPlanet();
        }

        @Test
        public void namePropertyIsCleared()
        {
            assertEquals("", nameInput.get());
        }

        @Test
        public void climateDescriptionPropertyIsCleared()
        {
            assertEquals("", climateDescriptionInput.get());
        }

        @Test
        public void distanceFromStarPropertyIsCleared()
        {
            assertEquals("", distanceFromStarAuInput.get());
        }

        @Test
        public void hasAtmosphereIsReset()
        {
            assertFalse(hasAtmosphereInput.get());
        }

        @Test
        public void hasLifeIsReset()
        {
            assertFalse(hasLifeInput.get());
        }

        @Test
        public void statusMessageIsCorrect()
        {
            String expectedStatusMessage = "Planet submitted: Planet";

            assertEquals(expectedStatusMessage, statusMessageInput.get());
        }

        @Test
        public void planetIsInStorage()
        {
            Planet insertedPlanet = uow.getPlanets().getFirst();
            assertNotNull(insertedPlanet);
        }

        // TODO more tests to verify planet data is correct after loading from storage
    }

    @Nested class GivenEmptyName
    {
        @BeforeEach
        public void setupProperties()
        {
            // act
            // add data
            nameInput.set("");

            // action
            vm.addPlanet();
        }

        @Test
        public void statusMessagePropertyIsUpdatedWithFailureMessage()
        {
            // IllegalArgumentException("Planet name cannot be blank.");
            String expectedMessage = "Planet name cannot be blank.";
            statusMessageInput.get().contains(expectedMessage);
        }

        @Test
        public void planetIsNotStored(){
            assertEquals(0,uow.getPlanets().size());
        }
    }
}
