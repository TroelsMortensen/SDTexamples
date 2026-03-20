package kiss;

public class Example
{
    public String getAgeStatus(int age) {
        if (age < 0) return "Invalid";
        if (age < 13) return "Child";
        if (age < 20) return "Teenager";
        if (age < 65) return "Adult";
        return "Senior";
    }

    public String getAgeStatus1(int age) {
        return (age < 0) ? "Invalid" :
            (age < 13) ? "Child" :
                (age < 20) ? "Teenager" :
                    (age < 65) ? "Adult" : "Senior";
    }
}
