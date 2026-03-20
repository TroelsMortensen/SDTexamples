package state.phone.withstate;

class Sound implements PhoneState
{

    public Sound(Phone phone)
    {
        phone.setVolume(50);
    }

    @Override
    public void receiveCall(Phone phone)
    {
        System.out.println("RING RING");
    }

    @Override
    public void receiveText(Phone phone)
    {
        System.out.println("BEEP");
    }

    @Override
    public void setSound(Phone phone)
    {
        // already here
    }

    @Override
    public void setSilent(Phone phone)
    {
        phone.setState(new Silent(phone));
    }

    @Override
    public void volumeUp(Phone phone)
    {
        int currentVolume = phone.getVolume();
        if (currentVolume < 100)
        {
            phone.setVolume(currentVolume + 1);
        }
    }

    @Override
    public void volumeDown(Phone phone)
    {
        int currentVolume = phone.getVolume();
        if (currentVolume == 1)
        {
            phone.setSilent();
        }
        else
        {
            phone.setVolume(currentVolume - 1);
        }
    }
}
