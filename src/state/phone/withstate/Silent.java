package state.phone.withstate;

class Silent implements PhoneState
{

    public Silent(Phone phone)
    {
        phone.setVolume(0);
    }

    @Override
    public void receiveCall(Phone phone)
    {
        System.out.println("Show call on screen");
    }

    @Override
    public void receiveText(Phone phone)
    {
        System.out.println("Show text on screen");
    }

    @Override
    public void setSound(Phone phone)
    {
        phone.setState(new Sound(phone));
    }

    @Override
    public void setSilent(Phone phone)
    {
        // already here
    }

    @Override
    public void volumeUp(Phone phone)
    {
        phone.setVolume(1);
        phone.setState(new Sound(phone));
    }

    @Override
    public void volumeDown(Phone phone)
    {
        // already at 0
    }
}
