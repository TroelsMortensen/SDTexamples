package presentation.viewmodels;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.util.HashMap;
import java.util.Map;

public class ShowPlanetViewModel {
    private final Map<Integer, PlanetListItem> demoData = new HashMap<>();

    private final StringProperty id = new SimpleStringProperty("-");
    private final StringProperty name = new SimpleStringProperty("-");
    private final StringProperty climateDescription = new SimpleStringProperty("-");
    private final StringProperty distanceFromStarAu = new SimpleStringProperty("-");
    private final StringProperty hasAtmosphere = new SimpleStringProperty("-");
    private final StringProperty hasLife = new SimpleStringProperty("-");
    private final StringProperty statusMessage = new SimpleStringProperty("Waiting for a selected planet.");

    public ShowPlanetViewModel() {
        demoData.put(1, new PlanetListItem(1, "Kepler-442b", "Temperate with seasonal variation", 0.409, true, true));
        demoData.put(2, new PlanetListItem(2, "Proxima Centauri b", "Cold and windy", 0.048, true, false));
        demoData.put(3, new PlanetListItem(3, "TRAPPIST-1e", "Mild with dense cloud cover", 0.029, true, false));
    }

    public void loadById(Integer planetId) {
        if (planetId == null) {
            statusMessage.set("No planet was selected.");
            return;
        }
        PlanetListItem item = demoData.get(planetId);
        if (item == null) {
            statusMessage.set("Planet with id " + planetId + " was not found.");
            return;
        }

        id.set(Integer.toString(item.id()));
        name.set(item.name());
        climateDescription.set(item.climateDescription());
        distanceFromStarAu.set(String.format("%.3f", item.distanceFromStarAu()));
        hasAtmosphere.set(Boolean.toString(item.hasAtmosphere()));
        hasLife.set(Boolean.toString(item.hasLife()));
        statusMessage.set("Showing details for " + item.name() + ".");
    }

    public StringProperty idProperty() {
        return id;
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

    public StringProperty hasAtmosphereProperty() {
        return hasAtmosphere;
    }

    public StringProperty hasLifeProperty() {
        return hasLife;
    }

    public StringProperty statusMessageProperty() {
        return statusMessage;
    }
}
