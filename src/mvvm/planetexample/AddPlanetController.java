package mvvm.planetexample;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class AddPlanetController implements Initializable
{

    @FXML private TextField nameField;
    @FXML private TextField climateField;
    @FXML private TextField distanceField;
    @FXML private Label statusLabel;
    @FXML private Button addButton;
    private final AddPlanetViewModel viewModel;

    // ControllerFactory can call this constructor
    public AddPlanetController(AddPlanetViewModel viewModel)
    {
        this.viewModel = viewModel;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources)
    {
        // View <-> ViewModel bindings
        nameField.textProperty().bindBidirectional(viewModel.nameProperty());
        climateField.textProperty().bindBidirectional(viewModel.climateProperty());
        distanceField.textProperty().bindBidirectional(viewModel.distanceAuProperty());
        statusLabel.textProperty().bind(viewModel.statusMessageProperty());
        addButton.disableProperty().bind(viewModel.canAddProperty().not());
    }

    @FXML
    private void handleAdd()
    {
        viewModel.addPlanet();
    }

    @FXML
    private void handleCancel()
    {
        viewModel.cancel();
    }

}
