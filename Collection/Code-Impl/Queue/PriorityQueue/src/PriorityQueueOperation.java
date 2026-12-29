import java.util.PriorityQueue;

public class PriorityQueueOperation {

    public static void main(String[] args) {

        PriorityQueue<Integer> patients = new PriorityQueue<>();

        // Add patient priorities
        patients.add(3); // Normal
        patients.add(1); // Critical
        patients.add(2); // Serious
        patients.add(5); // Less urgent

        System.out.println("Patient Priorities: " + patients);

        // Check highest-priority patient
        System.out.println("Next Priority: " + patients.peek());

        // Treat patients based on priority
        System.out.println("\nTreating Patients:");

        while (!patients.isEmpty()) {
            System.out.println("Treating priority: " + patients.poll());
        }

        System.out.println("Remaining Patients: " + patients);
    }
}