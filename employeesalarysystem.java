class Employee {
    private int id;
    private String name;
    private double basicSalary;

    public Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public String getName() { return name; }

    public double calculateGrossSalary() {
        double hra = 0.20 * basicSalary;
        double da = 0.10 * basicSalary;
        double bonus = (basicSalary > 50000) ? (0.05 * basicSalary) : 0.0;
        return basicSalary + hra + da + bonus;
    }

    public void displayDetails() {
        System.out.printf("ID: %d | Name: %s | Basic: %.2f | Gross: %.2f%n",
                id, name, basicSalary, calculateGrossSalary());
    }

    public static Employee getHigherPaidEmployee(Employee e1, Employee e2) {
        return (e1.calculateGrossSalary() >= e2.calculateGrossSalary()) ? e1 : e2;
    }
}

public class employeesalarysystem {
    public static void main(String[] args) {
        Employee e1 = new Employee(1, "Tanush", 45000);
        Employee e2 = new Employee(2, "Ankit", 60000);
        Employee e3 = new Employee(3, "Krish", 52000);

        e1.displayDetails();
        e2.displayDetails();
        e3.displayDetails();

        Employee higher = Employee.getHigherPaidEmployee(e1, e2);
        System.out.println("Higher Paid (e1 vs e2): " + higher.getName());
    }
}
