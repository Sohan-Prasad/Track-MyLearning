package marker;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class MarkerInterface {
    public void markerInterfaceAction() throws IOException {
        Employee employee = new Employee(101, "Sohan", 35000);

        FileOutputStream file = new FileOutputStream("employee.txt");

        ObjectOutputStream output = new ObjectOutputStream(file);

        output.writeObject(employee);

        output.close();

        System.out.println("Employee object saved successfully in Byte Stream file in a file");
    }
}
