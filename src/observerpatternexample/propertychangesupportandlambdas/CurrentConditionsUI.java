package observerpatternexample.propertychangesupportandlambdas;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class CurrentConditionsUI extends StackPane
{
    private final Label label;

    public CurrentConditionsUI()
    {
        label = new Label("Current Conditions");
        setAlignment(Pos.CENTER);
        getChildren().add(label);
    }

    public void setText(String text)
    {
        Platform.runLater(
            () -> label.setText(text)
        );
    }
}
