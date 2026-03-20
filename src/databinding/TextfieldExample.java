package databinding;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.control.TextField;

public class TextfieldExample
{
    public static void main(String[] args)
    {
        TextField textfield = new TextField();
        StringProperty textFieldContent = new SimpleStringProperty();
        textfield.textProperty().bindBidirectional(textFieldContent);
    }
}














