package nestedclasses;

public class Calculator
{
    public static int add(int a, int b)
    {
        if (a < 0)
        {
            throw new IllegalArgumentException();
        }
        if (b > 10)
        {
            throw new IllegalArgumentException();
        }
        return a + b;
    }

    public static int divide(int a, int b)
    {
        if (b <= 0)
        {
            throw new IllegalArgumentException();
        }
        if (a > 100)
        {
            throw new IllegalArgumentException();
        }
        return a / b;
    }
}
