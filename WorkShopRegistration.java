import java.util.HashSet;
import java.util.Objects;

class Student {
    private int regNumber;
    private String name;

    public Student(int regNumber, String name) {
        this.regNumber = regNumber;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return regNumber == student.regNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(regNumber);
    }

    @Override
    public String toString() {
        return regNumber + " - " + name;
    }
}

public class WorkShopRegistration {
    public static void main(String[] args) {
        HashSet<Student> registered = new HashSet<>();

        Student s1 = new Student(101, "Tanush");
        Student s2 = new Student(106, "Ritik");
        Student s3 = new Student(102, "Raghav");

        registered.add(s1);
        registered.add(s2); 
        registered.add(s3);

        System.out.println("Registered Students: " + registered);
        System.out.println("Is 101 registered? " + registered.contains(new Student(101, "")));
    }
}
