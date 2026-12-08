import java.util.ArrayList;
import java.util.HashMap;

class Course {
    private String courseCode;
    private String courseName;
    private int maxCapacity;

    public Course(String courseCode, String courseName, int maxCapacity) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.maxCapacity = maxCapacity;
    }

    public String getCourseCode() { return courseCode; }
    public int getMaxCapacity() { return maxCapacity; }
}

class Student {
    private int studentId;
    private String name;

    public Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public int getStudentId() { return studentId; }

    @Override
    public String toString() {
        return studentId + ": " + name;
    }
}

public class CourseRegistrationSystem {
    private HashMap<String, Course> courses = new HashMap<>();
    private HashMap<String, ArrayList<Student>> enrollments = new HashMap<>();

    public void addCourse(Course c) {
        courses.putIfAbsent(c.getCourseCode(), c);
        enrollments.putIfAbsent(c.getCourseCode(), new ArrayList<>());
    }

    public void registerStudent(String courseCode, Student s) {
        Course course = courses.get(courseCode);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        ArrayList<Student> list = enrollments.get(courseCode);
        for (Student enrolled : list) {
            if (enrolled.getStudentId() == s.getStudentId()) {
                System.out.println("Student already registered in " + courseCode);
                return;
            }
        }

        if (list.size() >= course.getMaxCapacity()) {
            System.out.println("Course " + courseCode + " is full.");
            return;
        }

        list.add(s);
    }

    public void displayStudents(String courseCode) {
        System.out.println("Enrolled in " + courseCode + ": " + enrollments.get(courseCode));
    }

    public static void main(String[] args) {
        CourseRegistrationSystem sys = new CourseRegistrationSystem();
        sys.addCourse(new Course("CS101", "Java Programming", 2));

        Student s1 = new Student(1, "Tanush");
        Student s2 = new Student(2, "Aryan");
        Student s3 = new Student(3, "Zameer");

        sys.registerStudent("CS101", s1);
        sys.registerStudent("CS101", s1); 
        sys.registerStudent("CS101", s2);
        sys.registerStudent("CS101", s3); 

        sys.displayStudents("CS101");
    }
}