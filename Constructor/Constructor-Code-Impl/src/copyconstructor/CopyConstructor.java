package copyconstructor;

import entities.Student;

public class CopyConstructor {

    public void getCopyConstructorAction() throws CloneNotSupportedException {
        Student student = new Student(101,"sohan");
        System.out.println("entities.Student rollNo: "+student.getRollNo());
        System.out.println("entities.Student name: "+student.getName());
        System.out.println("============After Copy Constructor=========");
        Student student1 = new Student(student);
        System.out.println("Student1 rollNo: "+student1.getRollNo());
        System.out.println("Student1 name: "+student1.getName());
        student.setName("Prasad");
        student.setRollNo(102);
        System.out.println("entities.Student rollNo: "+student.getRollNo());
        System.out.println("entities.Student name: "+student.getName());
        System.out.println("Student1 rollNo: "+student1.getRollNo());
        System.out.println("Student1 name: "+student1.getName());
    }
}
