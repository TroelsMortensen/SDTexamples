package observerpatternexample.withpropertychangesubject;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class CurrentConditionsUI extends StackPane implements PropertyChangeListener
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

    @Override
    public void propertyChange(PropertyChangeEvent evt)
    {
        int i = (int)evt.getNewValue();
        String s = String.valueOf(i);
        setText(s);
    }
}
