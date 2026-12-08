class Student {
    private int rollNumber;
    private String name;
    private double mark1, mark2, mark3;

    public Student(int rollNumber, String name, double mark1, double mark2, double mark3) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    public int getRollNumber() { return rollNumber; }
    public String getName() { return name; }
    public double getMark1() { return mark1; }
    public double getMark2() { return mark2; }
    public double getMark3() { return mark3; }

    public double calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    public double calculatePercentage() {
        return (calculateTotal() / 300.0) * 100.0;
    }

    public char calculateGrade() {
        double pct = calculatePercentage();
        if (pct >= 90) return 'A';
        else if (pct >= 75) return 'B';
        else if (pct >= 60) return 'C';
        else return 'D';
    }

    public void displayResult() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.printf("Total Marks: %.0f / 300%n", calculateTotal());
        System.out.printf("Percentage: %.1f%%%n", calculatePercentage());
        System.out.println("Grade: " + calculateGrade());
    }
}

public class studentresultsystem {
    public static void main(String[] args) {
        Student s = new Student(23, "Tanush", 85, 88, 82);
        s.displayResult();
    }
}
