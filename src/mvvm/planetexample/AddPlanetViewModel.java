package mvvm.planetexample;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class AddPlanetViewModel
{

    private final StringProperty name = new SimpleStringProperty("");
    private final StringProperty climate = new SimpleStringProperty("");
    private final StringProperty distanceAu = new SimpleStringProperty("");
    private final StringProperty statusMessage = new SimpleStringProperty("");
    private final BooleanProperty canAdd = new SimpleBooleanProperty(false);
    private final PlanetService planetService;

    public AddPlanetViewModel(PlanetService planetService)
    {
        this.planetService = planetService;

        name.addListener((obs, oldV, newV) -> validate());
        climate.addListener((obs, oldV, newV) -> validate());
        distanceAu.addListener((obs, oldV, newV) -> validate());
        validate();
    }

    public void addPlanet()
    {
        try
        {
            double parsedDistance = Double.parseDouble(distanceAu.get().trim());
            CreatePlanetRequest request = new CreatePlanetRequest(name.get().trim(), climate.get().trim(),
                parsedDistance);

            planetService.addPlanet(request);

            statusMessage.set("Planet added: " + name.get().trim());
            name.set("");
            climate.set("");
            distanceAu.set("");
        }
        catch (NumberFormatException e)
        {
            statusMessage.set("Distance must be a valid number.");
        }
        catch (Exception e)
        {
            statusMessage.set("Could not add planet: " + e.getMessage());
        }
    }

    public void cancel()
    {
        // can we cancel? Need a confirmation popup?
        ViewManager.showView("MainView");
    }

    private void validate()
    {
        boolean validName = !name.get().isBlank();
        boolean validClimate = !climate.get().isBlank();
        boolean validDistance = isDouble(distanceAu.get());
        canAdd.set(validName && validClimate && validDistance);
    }

    private boolean isDouble(String value)
    {
        try
        {
            Double.parseDouble(value == null ? "" : value.trim());
            return true;
        }
        catch (Exception e)
        {
            return false;
        }
    }

    // Properties exposed for binding
    public StringProperty nameProperty() { return name; }

    public StringProperty climateProperty() { return climate; }

    public StringProperty distanceAuProperty() { return distanceAu; }

    public StringProperty statusMessageProperty() { return statusMessage; }

    public BooleanProperty canAddProperty() { return canAdd;}
}
