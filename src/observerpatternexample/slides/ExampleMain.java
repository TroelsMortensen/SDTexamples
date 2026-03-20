package observerpatternexample.slides;

public class ExampleMain
{
    public static void main(String[] args)
    {
        ConcreteSubject subject = new ConcreteSubject();
        ConcreteListener listener1 = new ConcreteListener();
        ConcreteListener listener2 = new ConcreteListener();

//        subject.addListener(listener1);
//        subject.addListener(listener2);

        subject.updateData();
    }
}
