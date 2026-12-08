abstract class Employee {
    protected int id;
    protected String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract double calculateSalary();

    void printPayslip() {
        System.out.println("ID: " + id + " | Name: " + name + " | Salary: $" + calculateSalary());
    }
}

class PermanentEmployee extends Employee {
    private double monthlyBase;

    PermanentEmployee(int id, String name, double monthlyBase) {
        super(id, name);
        this.monthlyBase = monthlyBase;
    }

    @Override
    double calculateSalary() {
        return monthlyBase;
    }

    // Overloaded version in PermanentEmployee supporting bonus/incentive
    double calculateSalary(double bonus) {
        return monthlyBase + bonus;
    }
}

class ContractEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    ContractEmployee(int id, String name, double hourlyRate, int hoursWorked) {
        super(id, name);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}

class CommissionEmployee extends Employee {
    private double baseSalary;
    private double salesAmount;
    private double commissionRate;

    CommissionEmployee(int id, String name, double baseSalary, double salesAmount, double commissionRate) {
        super(id, name);
        this.baseSalary = baseSalary;
        this.salesAmount = salesAmount;
        this.commissionRate = commissionRate;
    }

    @Override
    double calculateSalary() {
        return baseSalary + (salesAmount * commissionRate);
    }
}

public class PayrollSystemDemo {
    public static void main(String[] args) {
        PermanentEmployee perm = new PermanentEmployee(1, "Mohit", 5000.0);
        Employee[] payroll = {
            perm,
            new ContractEmployee(2, "Tanush", 45.0, 120),
            new CommissionEmployee(3, "Nitish", 2000.0, 25000.0, 0.08)
        };

        System.out.println("=== Payroll Report ===");
        double totalPayroll = 0.0;
        for (Employee emp : payroll) {
            emp.printPayslip();
            totalPayroll += emp.calculateSalary();
        }

        System.out.println("Maya with $750 performance bonus: $" + perm.calculateSalary(750.0));
        System.out.println("Total Base Payroll: $" + totalPayroll);
    }
}
