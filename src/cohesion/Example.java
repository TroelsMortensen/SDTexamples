package cohesion;

// 1. Data Responsibility
record Employee(String name, double hourlyRate)
{}

// 2. Logic Responsibility
class SalaryCalculator {
    public double calculatePay(Employee employee, int hours) {
        return employee.hourlyRate() * hours;
    }
}

// 3. Persistence Responsibility
class EmployeeDataManager {
    public void save(Employee employee) {
        // ...
    }
}

// 4. Notification Responsibility
class EmailService {
    public void sendWelcomeEmail(Employee employee) {
        // ...
    }
}
