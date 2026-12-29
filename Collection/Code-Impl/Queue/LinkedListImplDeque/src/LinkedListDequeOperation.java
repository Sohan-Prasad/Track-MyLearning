import java.util.Deque;
import java.util.LinkedList;

public class LinkedListDequeOperation {

    public static void main(String[] args) {

        Deque<String> patients = new LinkedList<>();

        // 1. Add normal patients at end
        patients.addLast("Patient-101");
        patients.addLast("Patient-102");
        patients.addLast("Patient-103");

        System.out.println("Patient Queue: " + patients);

        // 2. Add emergency patient at beginning
        patients.addFirst("Emergency-Patient");

        System.out.println("After Emergency: " + patients);

        // 3. Check first patient
        System.out.println("Next Patient: " + patients.peekFirst());

        // 4. Treat first patient
        System.out.println("Treating: " + patients.removeFirst());

        // 5. Remove last patient
        System.out.println("Removed: " + patients.removeLast());

        // 6. Display remaining patients
        System.out.println("Remaining Patients: " + patients);
    }
}