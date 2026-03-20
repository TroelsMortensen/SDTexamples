package databinding;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class IntegerExample
{
    public static void main(String[] args)
    {
        IntegerProperty a = new SimpleIntegerProperty(10);
        IntegerProperty b = new SimpleIntegerProperty(20);

        System.out.println("Before bindBidirectional: a=" + a.get() + ", b=" + b.get());

        a.bindBidirectional(b);
        System.out.println("After bindBidirectional: a=" + a.get() + ", b=" + b.get());

        a.set(100);
        System.out.println("After a.set(100): a=" + a.get() + ", b=" + b.get());

        b.set(200);
        System.out.println("After b.set(200): a=" + a.get() + ", b=" + b.get());
    }
}
