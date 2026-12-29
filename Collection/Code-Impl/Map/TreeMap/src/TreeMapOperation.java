import java.util.Map;
import java.util.TreeMap;

public class TreeMapOperation{
    public static void main(String[] args) {

        // Roll number -> Student marks
        TreeMap<Integer, Integer> students = new TreeMap<>();

        // Adding student records
        students.put(105, 85);
        students.put(102, 92);
        students.put(104, 78);
        students.put(101, 95);
        students.put(103, 88);

        System.out.println("Student Results: " + students);

        // Get marks using roll number
        System.out.println("Marks of 103: " + students.get(103));

        // Get first and last student records
        System.out.println("First Entry: " + students.firstEntry());
        System.out.println("Last Entry: " + students.lastEntry());

        // Get students with roll numbers below 104
        System.out.println("Before 104: " + students.headMap(104));

        // Get students with roll numbers from 103 onwards
        System.out.println("From 103: " + students.tailMap(103));

        // Update marks
        students.put(103, 90);

        // Remove a student
        students.remove(105);

        // Display final records
        System.out.println("\nFinal Student Results:");

        for (Map.Entry<Integer, Integer> entry : students.entrySet()) {
            System.out.println("Roll No: " + entry.getKey()
                    + " | Marks: " + entry.getValue());
        }
    }
}