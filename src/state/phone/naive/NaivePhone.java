package state.phone.naive;

public class NaivePhone implements Phone
{
    private boolean silent = true;
    private int currentVolume = 0;

    public NaivePhone()
    {
    }

    public void setSilent()
    {
        this.silent = true;
        currentVolume = 0;
    }

    public void setSound()
    {
        this.silent = false;
        currentVolume = 1;
    }

    @Override
    public void receiveCall()
    {
        if (silent)
        {
            System.out.println("Phone receives a call silently.");
        }
        else
        {
            System.out.println("Phone rings loudly for an incoming call.");
        }
    }

    @Override
    public void receiveText()
    {
        if (silent)
        {
            System.out.println("Phone receives a text silently.");
        }
        else
        {
            System.out.println("Phone plays a text notification sound.");
        }
    }

    @Override
    public void turnVolumeUp()
    {
        if(currentVolume < 100){
            currentVolume++;
        }
        this.silent = false;
    }

    @Override
    public void turnVolumeDown()
    {
        if(currentVolume > 1)
        {
            currentVolume--;
        }
        if(currentVolume == 0) {
            this.silent = true;
        }
    }
}
