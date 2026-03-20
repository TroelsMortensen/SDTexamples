package coupling;

public class LowCoupling
{
    private final HelperClass helper;

    public LowCoupling(HelperClass helper)
    {
        this.helper = helper;
    }

    public void doCalculation()
    {
        int result = helper.compute();
        System.out.println(result);
    }
}
