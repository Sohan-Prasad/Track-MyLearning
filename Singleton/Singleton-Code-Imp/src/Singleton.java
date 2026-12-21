import breaksingleton.WaysToBreakSingleton;
import entity.EmployeeService;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

public class Singleton {
    public static void main(String[] args) throws ClassNotFoundException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException, IOException, CloneNotSupportedException {

        System.out.println("========SINGLETON BEHAVIOUR=========");
        EmployeeService employeeService = EmployeeService.getInstance();
        EmployeeService employeeService1 = EmployeeService.getInstance();
        System.out.println("Employee1: "+employeeService.hashCode());
        System.out.println("Employee2: "+employeeService1.hashCode());
        System.out.println("*********************WAY'S TO BREAK SINGLETON PATTERN**********************");
        WaysToBreakSingleton waysToBreakSingleton = new WaysToBreakSingleton();

        System.out.println("Employee1: "+ (waysToBreakSingleton.usingReflectionApi()).hashCode());
        System.out.println("Employee2: "+employeeService.hashCode());

        System.out.println("Employee1: "+waysToBreakSingleton.usingSerializable(employeeService).hashCode());
        System.out.println("Employee2: "+employeeService.hashCode());

        System.out.println("Employee1: "+waysToBreakSingleton.usingClonable(employeeService).hashCode());
        System.out.println("Employee2: "+employeeService.hashCode());

    }
}