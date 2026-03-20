package observerpatternexample.basicpattern;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import observerpatternexample.basicpattern.observertooling.Listener;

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

    public void notify(Object arg)
    {
        int i = (int)arg;
        String s = String.valueOf(i);
        setText(s);
    }
}
