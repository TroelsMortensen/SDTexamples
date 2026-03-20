package nestedclasses;

public class CalculatorTest
{
    public static void main(String[] args)
    {
        int inputA = 3;
        int inputB = 4;
        int expected = 7;
        int result = Calculator.add(inputA, inputB);

        String message = expected == result ? "Success" : "Failure";
        System.out.println(message);
    }

}
