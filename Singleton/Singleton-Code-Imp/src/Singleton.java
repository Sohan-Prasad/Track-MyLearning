
public class Singleton {
    public static void main(String[] args) {
        System.out.println("========SINGLETON BEHAVIOUR=========");
        EmployeeService employeeService = EmployeeService.getInstance();
        EmployeeService employeeService1 = EmployeeService.getInstance();
        System.out.println("Employee1: "+employeeService.hashCode());
        System.out.println("Employee2: "+employeeService1.hashCode());
    }
}