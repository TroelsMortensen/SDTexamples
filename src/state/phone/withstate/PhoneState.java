package state.phone.withstate;

interface PhoneState
{
    void receiveCall(Phone phone);
    void receiveText(Phone phone);
    void setSound(Phone phone);
    void setSilent(Phone phone);
    void volumeUp(Phone phone);
    void volumeDown(Phone phone);
}
