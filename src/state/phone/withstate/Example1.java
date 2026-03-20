package state.phone.withstate;

public class Example1
{
    public static void main(String[] args) {
        Phone myPhone = new Phone();

        // RIGHT: Just tell the phone what happened.
        // The phone decides if it should ring, vibrate, or stay silent.
        myPhone.volumeDown();
        myPhone.receiveCall();

        myPhone.volumeUp();
        myPhone.receiveCall();
    }
}
