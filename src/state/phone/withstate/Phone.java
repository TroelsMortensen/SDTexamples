package state.phone.withstate;

public class Phone
{
    private int currentVolume = 0;
    private PhoneState currentState;// = new Silent();

    public void setSound()
    {
        currentState.setSound(this);
    }

    public void setSilent()
    {
        currentState.setSilent(this);
    }

    public void receiveCall()
    {
        currentState.receiveCall(this);
    }

    public void receiveText()
    {
        currentState.receiveText(this);
    }

    public void volumeUp()
    {
        currentState.volumeUp(this);
    }

    public void volumeDown()
    {
        currentState.volumeDown(this);
    }

    // internal methods, used by the states
    void setState(PhoneState newState)
    {
        currentState = newState;
    }

    void setVolume(int newVolume)
    {
        currentVolume = newVolume;
    }

    int getVolume()
    {
        return currentVolume;
    }
}
