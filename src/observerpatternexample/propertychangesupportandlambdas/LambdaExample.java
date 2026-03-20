package observerpatternexample.propertychangesupportandlambdas;

import java.util.function.Consumer;

public class LambdaExample
{
    public static void main(String[] args)
    {
        Printer printer = new PrinterImpl();
        Printer printer2 = new Printer(){
            @Override
            public void print(String text)
            {
                System.out.println(text);
            }
        };
        Printer printer3 = (text) -> System.out.println(text);

        printer.print("hello");
        printer2.print("world");
        printer3.print("hello world");

        Consumer<Integer> con = (input) -> {};
        con.accept(42);
    }
}

interface Printer
{
    void print(String text);
}

class PrinterImpl implements Printer
{

    @Override
    public void print(String text)
    {
        System.out.println(text);
    }
}
