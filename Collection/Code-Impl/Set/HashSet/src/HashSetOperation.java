import java.util.HashSet;

public class HashSetOperation {

    public static void main(String[] args) {

        HashSet<String> students = new HashSet<>();

        // 1. Register students
        students.add("Sohan");
        students.add("Rahul");
        students.add("Kiran");
        students.add("David");

        System.out.println("Registered Students: " + students);

        // 2. Register duplicate student
        students.add("Sohan");

        System.out.println("After Duplicate Registration: " + students);

        // 3. Check student registration
        System.out.println("Is Rahul Registered? "
                + students.contains("Rahul"));

        // 4. Remove student
        students.remove("David");

        System.out.println("After Removing David: " + students);

        // 5. Get total registered students
        System.out.println("Total Students: " + students.size());

        // 6. Display all students
        System.out.println("Student List:");

        for (String student : students) {
            System.out.println(student);
        }

        // 7. Clear registrations
        students.clear();

        System.out.println("After Clear: " + students);
    }
}