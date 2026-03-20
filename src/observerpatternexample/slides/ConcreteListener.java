package observerpatternexample.slides;

import observerpatternexample.basicpattern.observertooling.Listener;

public class ConcreteListener
{
    public void notify(Object arg)
    {
        if(!(arg instanceof int)) return;
        int data = (int)arg;
        // .. do something
    }
}
