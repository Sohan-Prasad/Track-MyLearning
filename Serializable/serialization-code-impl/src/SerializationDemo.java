import deserialization.DeSerializeEmployee;
import entity.Employee;
import serialization.SerializeEmployee;

import java.io.IOException;

public class SerializationDemo {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        System.out.println("=====SERIALIZED EMPLOYEE========");
        Employee employee = new Employee(101, "Sohan", "Java Backend", 45000);
        System.out.println("Serialized Employee Details: "+employee);
        SerializeEmployee serializeEmployee = new SerializeEmployee();
        serializeEmployee.serializeEmployee();

        System.out.println("=====DE-SERIALIZED EMPLOYEE========");
        DeSerializeEmployee deSerializeEmployee = new DeSerializeEmployee();
        deSerializeEmployee.deSerializeEmployee();

    }
}
