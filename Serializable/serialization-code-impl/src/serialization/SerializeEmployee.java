package serialization;

import entity.Employee;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializeEmployee {
    public void serializeEmployee() throws IOException {
        ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream("C:\\Users\\AdisharlapalliSohanP\\Desktop\\Track-MyLearning\\Serializable\\serialization-code-impl\\employee.txt"));
        Employee employee = new Employee(101, "Sohan", "Java Backend", 45000);
        outputStream.writeObject(employee);
        outputStream.close();
    }
}
