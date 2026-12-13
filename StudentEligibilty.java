class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void checkEligibility() throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Student " + name + " is under 18 (Age: " + age + ").");
        }
        System.out.println("Student is Eligible");
    }
}

public class StudentEligibility {
    public static void main(String[] args) {
        Student s1 = new Student("Rohan", 20);
        Student s2 = new Student("Ananya", 16);

        try {
            System.out.print(s1 + " -> ");
            s1.checkEligibility();
        } catch (InvalidAgeException e) {
            System.out.println("Eligibility Failed: " + e.getMessage());
        }

        try {
            s2.checkEligibility();
        } catch (InvalidAgeException e) {
            System.out.println("Eligibility Failed: " + e.getMessage());
        }
    }
}
