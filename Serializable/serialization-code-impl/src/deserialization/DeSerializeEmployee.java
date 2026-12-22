package deserialization;

import entity.Employee;

import java.io.*;

public class DeSerializeEmployee {
    public void deSerializeEmployee() throws IOException, ClassNotFoundException {
        ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("C:\\Users\\AdisharlapalliSohanP\\Desktop\\Track-MyLearning\\Serializable\\serialization-code-impl\\employee.txt"));
        Employee employee = (Employee) inputStream.readObject();
        System.out.println("De-Serialized Employee Details: "+employee);
    }
}
