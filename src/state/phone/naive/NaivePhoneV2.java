package state.phone.naive;

public class NaivePhoneV2 implements Phone
{
    private boolean silent = true;
    private int currentVolume = 0;
    private boolean isDND = false;
    private int batteryPct;

    public NaivePhoneV2()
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

    public void toggleDND()
    {
        isDND = !isDND;
    }

    @Override
    public void receiveCall()
    {
        if (batteryPct < 20) {
            if (isDND) {
                System.out.println("LPM + DND: Total Silence.");
            } else {
                if (isPriority()) {
                    System.out.println("LPM: Low-energy vibration for priority call.");
                } else {
                    System.out.println("LPM: Ignored to save battery.");
                }
            }
        } else if (isDND)
        {
            if (isPriority()) {
                if (silent) {
                    System.out.println("Priority call: vibrating silently.");
                } else {
                    System.out.println("Priority call: ringing at volume " + currentVolume);
                }
            } else {
                System.out.println("DND: Call blocked.");
            }
        }
        else if (silent)
        {
            System.out.println("Phone receives a call silently.");
        }
        else
        {
            System.out.println("Phone rings loudly for an incoming call.");
        }
    }

    private boolean isPriority()
    {
        return false;
    }

    @Override
    public void receiveText()
    {
        if (isDND)
        {
            System.out.println("Blocked.");
        }
        else if (silent)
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
        if (currentVolume < 100)
        {
            currentVolume++;
        }
        this.silent = false;
    }

    @Override
    public void turnVolumeDown()
    {
        if (currentVolume > 1)
        {
            currentVolume--;
        }
        if (currentVolume == 0)
        {
            this.silent = true;
        }
    }
}
