package breaksingleton;

import entity.EmployeeService;

import java.awt.*;
import java.io.*;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class WaysToBreakSingleton {
    public EmployeeService usingReflectionApi() throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        System.out.println("==============USING REFLECTION API============");
        Class<?> reflectionClass = Class.forName("entity.EmployeeService");
        Constructor<EmployeeService> obj  = (Constructor<EmployeeService>) reflectionClass.getDeclaredConstructor();
        obj.setAccessible(true);
        return obj.newInstance();
    }
    private void serializable(EmployeeService employeeService,String path) throws IOException {
        ObjectOutputStream writeObject = new ObjectOutputStream(new FileOutputStream(path));
        writeObject.writeObject(employeeService);
        writeObject.close();
    }

    public EmployeeService usingSerializable(EmployeeService employeeService) throws IOException, ClassNotFoundException {
        System.out.println("=============USING SERIALIZABLE================");
       String path = "C:\\Users\\AdisharlapalliSohanP\\Desktop\\Track-MyLearning\\Custom-Immutable-Class\\Custom-Immutable-Class-Code-Impl\\employee.txt";
       serializable(employeeService,path);
       return deSerializable(path);
    }
    private EmployeeService deSerializable(String path) throws IOException, ClassNotFoundException {
        ObjectInputStream read = new ObjectInputStream(new FileInputStream(path));
        EmployeeService employeeService1 = (EmployeeService) read.readObject();
        return employeeService1;
    }

    public EmployeeService usingClonable(EmployeeService employeeService) throws CloneNotSupportedException {
        System.out.println("==============USING CLONABLE INTERFACE==============");
        return (EmployeeService) employeeService.clone();
    }
}
