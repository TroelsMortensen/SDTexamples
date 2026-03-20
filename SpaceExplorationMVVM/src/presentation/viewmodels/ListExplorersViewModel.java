package presentation.viewmodels;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import presentation.core.ViewManager;

public class ListExplorersViewModel {
    private final ObservableList<ExplorerListItem> explorers = FXCollections.observableArrayList();
    private final ObjectProperty<ExplorerListItem> selectedExplorer = new SimpleObjectProperty<>();
    private final StringProperty statusMessage = new SimpleStringProperty("Select an explorer to view details.");

    public ListExplorersViewModel() {
        refresh();
    }

    public void refresh() {
        explorers.setAll(
            new ExplorerListItem(1, "Commander Vega", "Kepler-442b"),
            new ExplorerListItem(2, "Dr. Rowan", "TRAPPIST-1e"),
            new ExplorerListItem(3, "Captain Nyx", "Proxima Centauri b")
        );
        statusMessage.set("Loaded " + explorers.size() + " demo explorers.");
    }

    public Integer getSelectedExplorerId() {
        ExplorerListItem item = selectedExplorer.get();
        return item == null ? null : item.id();
    }

    public void openSelectedExplorer() {
        Integer selectedExplorerId = getSelectedExplorerId();
        if (selectedExplorerId == null) {
            statusMessage.set("Please select an explorer first.");
            return;
        }
        ViewManager.showView("ShowExplorer", selectedExplorerId);
    }

    public ObservableList<ExplorerListItem> getExplorers() {
        return explorers;
    }

    public ObjectProperty<ExplorerListItem> selectedExplorerProperty() {
        return selectedExplorer;
    }

    public StringProperty statusMessageProperty() {
        return statusMessage;
    }
}
