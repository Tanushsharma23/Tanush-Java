import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return String.format("%d | %s | %s | %.2f", id, name, department, salary);
    }
}

public class EmployeeDirectory {
    public static void main(String[] args) {
        ArrayList<Employee> list = new ArrayList<>();
        list.add(new Employee(1, "Zaid", "IT", 75000));
        list.add(new Employee(2, "Aamir", "HR", 50000));
        list.add(new Employee(3, "Sara", "IT", 90000));
        list.add(new Employee(4, "Bilal", "Finance", 65000));

     
        list.sort(Comparator.comparingDouble(Employee::getSalary));
        System.out.println("Sorted by Salary (Asc): " + list);

        
        list.sort(Comparator.comparing(Employee::getName));
        System.out.println("Sorted by Name: " + list);

      
        System.out.println("IT Department:");
        for (Employee e : list) {
            if (e.getDepartment().equalsIgnoreCase("IT")) System.out.println(e);
        }

       
        list.sort(Comparator.comparingDouble(Employee::getSalary).reversed());
        List<Employee> top3 = list.subList(0, Math.min(3, list.size()));
        System.out.println("Top 3 Highest Paid: " + top3);
    }
}
