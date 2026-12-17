package entities;

public class Student implements Cloneable {
    int rollNo;
    String name;

    public Student() {
       this(-1);
    }
    public Student(int rollNo)
    {
        this(rollNo,"unknown");
    }

    public Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    public Student(Student student)
    {
        this.rollNo = student.rollNo;
        this.name = student.name;
    }





    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return "entities.Student{" +
                "rollNo=" + rollNo +
                ", name='" + name + '\'' +
                '}';
    }
}
