package coupling;

public class HighCoupling
{
    public void doCalculation()
    {
        int result = HelperClass.calculate();
        System.out.println(result);
    }
}
