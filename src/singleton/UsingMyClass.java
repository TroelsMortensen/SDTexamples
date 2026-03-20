package singleton;

public class UsingMyClass
{
    public static void main(String[] args)
    {
        MyClass instance = MyClass.getInstance();
        instance.printHello();
    }

}
