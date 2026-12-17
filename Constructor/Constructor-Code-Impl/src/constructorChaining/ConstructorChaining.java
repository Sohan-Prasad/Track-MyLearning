package constructorChaining;

import entities.Student;

public class ConstructorChaining {
    public void getConstructorChainingAction()
    {
        Student student = new Student();
        System.out.println("Student with empty constructor: "+student);

        Student student1 = new Student(23);
        System.out.println("Student with 1-args constructor: "+student1);

        Student student2 = new Student(25,"sohan");
        System.out.println("Student with all-args constructor: "+student2);

    }
}
