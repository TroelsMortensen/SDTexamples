package presentation.viewmodels;

import business.requests.CreatePlanetRequest;
import business.services.PlanetService;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import presentation.core.ViewManager;

public class AddPlanetViewModel {
    private final PlanetService planetService;

    private final StringProperty name = new SimpleStringProperty("");
    private final StringProperty climateDescription = new SimpleStringProperty("");
    private final StringProperty distanceFromStarAu = new SimpleStringProperty("");
    private final BooleanProperty hasAtmosphere = new SimpleBooleanProperty(false);
    private final BooleanProperty hasLife = new SimpleBooleanProperty(false);
    private final StringProperty statusMessage = new SimpleStringProperty("");
    private final BooleanProperty canAdd = new SimpleBooleanProperty(false);

    public AddPlanetViewModel(PlanetService planetService) {
        this.planetService = planetService;
        name.addListener((obs, oldValue, newValue) -> validate());
        climateDescription.addListener((obs, oldValue, newValue) -> validate());
        distanceFromStarAu.addListener((obs, oldValue, newValue) -> validate());
        validate();
    }

    public void addPlanet() {
        try {
            double distance = Double.parseDouble(distanceFromStarAu.get().trim());
            CreatePlanetRequest request = new CreatePlanetRequest(
                name.get().trim(),
                climateDescription.get().trim(),
                distance,
                hasAtmosphere.get(),
                hasLife.get()
            );
            planetService.createPlanet(request);
            statusMessage.set("Planet submitted (stub): " + request.name());
            name.set("");
            climateDescription.set("");
            distanceFromStarAu.set("");
            hasAtmosphere.set(false);
            hasLife.set(false);
        } catch (NumberFormatException e) {
            statusMessage.set("Distance must be a valid number.");
        } catch (Exception e) {
            statusMessage.set("Could not add planet: " + e.getMessage());
        }
        validate();
    }

    public void cancel() {
        ViewManager.showView("PlanetMenu");
    }

    private void validate() {
        boolean validName = !name.get().isBlank();
        boolean validClimate = !climateDescription.get().isBlank();
        boolean validDistance = isDouble(distanceFromStarAu.get());
        canAdd.set(validName && validClimate && validDistance);
    }

    private boolean isDouble(String value) {
        try {
            Double.parseDouble(value == null ? "" : value.trim());
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public StringProperty nameProperty() {
        return name;
    }

    public StringProperty climateDescriptionProperty() {
        return climateDescription;
    }

    public StringProperty distanceFromStarAuProperty() {
        return distanceFromStarAu;
    }

    public BooleanProperty hasAtmosphereProperty() {
        return hasAtmosphere;
    }

    public BooleanProperty hasLifeProperty() {
        return hasLife;
    }

    public StringProperty statusMessageProperty() {
        return statusMessage;
    }

    public BooleanProperty canAddProperty() {
        return canAdd;
    }
}
