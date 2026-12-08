class Person {
    protected String name;
    protected int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person constructor executed");
    }
}

class Employee extends Person {
    protected int employeeId;
    protected double salary;

    Employee(String name, int age, int employeeId, double salary) {
        super(name, age);
        this.employeeId = employeeId;
        this.salary = salary;
        System.out.println("Employee constructor executed");
    }
}

class Developer extends Employee {
    private String programmingLanguage;
    private String projectName;

    Developer(String name, int age, int employeeId, double salary,
              String programmingLanguage, String projectName) {
        super(name, age, employeeId, salary);
        this.programmingLanguage = programmingLanguage;
        this.projectName = projectName;
        System.out.println("Developer constructor executed");
    }

    void displayDetails() {
        System.out.println("\n--- Developer Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
        System.out.println("Language: " + programmingLanguage);
        System.out.println("Project: " + projectName);
    }
}

public class ConstructorChainingDemo {
    public static void main(String[] args) {
     
        Developer dev = new Developer("Tanush", 20, 97, 85000.0, "Java", "OrderCore");
        dev.displayDetails();
    }
}
