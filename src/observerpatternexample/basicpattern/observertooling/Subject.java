package observerpatternexample.basicpattern.observertooling;

import java.util.ArrayList;
import java.util.List;

public class Subject
{
    private final List<Listener> listeners = new ArrayList<>();

    public void addListener(Listener listener)
    {
        listeners.add(listener);
    }

    public void removeListener(Listener listener)
    {
        listeners.remove(listener);
    }

    protected void notifyListeners(SubjectEvent arg)
    {
        for(Listener listener : listeners)
        {
            listener.notify(arg);
        }
    }
}
