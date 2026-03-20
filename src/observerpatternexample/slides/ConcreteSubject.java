package observerpatternexample.slides;

import observerpatternexample.basicpattern.observertooling.Subject;

import java.util.Random;

public class ConcreteSubject extends Subject
{
    private int data;

    public void updateData()
    {
        data = new Random().nextInt();
//        notifyListeners(data);
    }
}
