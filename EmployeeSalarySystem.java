abstract class Employee {
    protected String name;
    protected int employeeId;

    public Employee(String name, int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    public abstract double calculateSalary();

    public void displayDetails() {
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Name        : " + name);
        System.out.println("Salary      : " + calculateSalary());
    }
}

class PermanentEmployee extends Employee {
    private double basicSalary;
    private double hra;
    private double da;

    public PermanentEmployee(String name, int employeeId, double basicSalary, double hra, double da) {
        super(name, employeeId);
        this.basicSalary = basicSalary;
        this.hra = hra;
        this.da = da;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + hra + da;
    }
}

class ContractEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public ContractEmployee(String name, int employeeId, int hoursWorked, double hourlyRate) {
        super(name, employeeId);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

public class EmployeeSalarySystem {
    public static void main(String[] args) {
        Employee permEmp = new PermanentEmployee("Tanush Sharma", 101, 30000, 6000, 4000);
        Employee contEmp = new ContractEmployee("Arun Singh", 102, 120, 500);

        System.out.println("--- Permanent Employee ---");
        permEmp.displayDetails();

        System.out.println("\n--- Contract Employee ---");
        contEmp.displayDetails();
    }
}