import java.util.Comparator;
import java.util.PriorityQueue;

class Patient {
    private static int counter = 0;
    private int patientId;
    private String name;
    private int priority;
    private int arrivalOrder;

    public Patient(int patientId, String name, int priority) {
        this.patientId = patientId;
        this.name = name;
        this.priority = priority;
        this.arrivalOrder = ++counter;
    }

    public int getPriority() { return priority; }
    public int getArrivalOrder() { return arrivalOrder; }

    @Override
    public String toString() {
        return name + " - Priority " + priority;
    }
}

public class HospitalQueue {
    public static void main(String[] args) {
        Comparator<Patient> patientComparator = Comparator
                .comparingInt(Patient::getPriority)
                .thenComparingInt(Patient::getArrivalOrder);

        PriorityQueue<Patient> queue = new PriorityQueue<>(patientComparator);

        queue.add(new Patient(1, "Patient A", 1));
        queue.add(new Patient(2, "Patient B", 2));
        queue.add(new Patient(3, "Patient C", 1));
        queue.add(new Patient(4, "Patient D", 3));

        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
}
