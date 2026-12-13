class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}

public class GenericPairDemo {
    public static void main(String[] args) {
        Pair<Integer, String> student = new Pair<>(101, "Aarav Sharma");
        Pair<String, Double> employee = new Pair<>("EMP-504", 75000.50);

        System.out.println("Student Info -> Roll No: " + student.getKey() + ", Name: " + student.getValue());
        System.out.println("Employee Info -> ID: " + employee.getKey() + ", Salary: ₹" + employee.getValue());
    }
}