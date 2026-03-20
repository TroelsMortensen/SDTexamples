package singleton;

public class MyClass
{
    private static MyClass instance;

    private MyClass() { }

    public static MyClass getInstance()
    {
        if(instance == null)
        {
            instance = new MyClass();
        }
        return instance;
    }

    public void printHello()
    {
        System.out.println("Hello");
    }
}
