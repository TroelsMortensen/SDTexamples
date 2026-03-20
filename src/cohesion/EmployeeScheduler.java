package cohesion;

public class EmployeeScheduler {
    private String name;
    private double hourlyRate;

    public EmployeeScheduler(String name, double hourlyRate) {
        this.name = name;
        this.hourlyRate = hourlyRate;
    }

    // 1. Business Logic
    public double calculatePay(int hours) {
        return hours * hourlyRate;
    }

    // 2. Database Logic (Unrelated to calculation)
    public void saveToDatabase() {
        System.out.println("Opening JDBC connection...");
        System.out.println("INSERT INTO employees VALUES ('" + name + "')");
        System.out.println("Closing connection.");
    }

    // 3. Notification Logic (Unrelated to DB or calculation)
    public void sendWelcomeEmail() {
        if (name.contains("@")) { // Simple validation
            System.out.println("Connecting to SMTP server...");
            System.out.println("Email sent to " + name);
        }
    }
}
