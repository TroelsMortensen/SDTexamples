package dependencyinjection;

public class MyService
{
    private DataManager dataManager;

    public MyService(DataManager dataManager)
    {
        this.dataManager = dataManager;
    }
}
