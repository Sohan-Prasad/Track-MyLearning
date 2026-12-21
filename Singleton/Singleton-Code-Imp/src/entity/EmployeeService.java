public class EmployeeService {
    private static EmployeeService employeeService = null;

    private EmployeeService(){}

    public static EmployeeService getInstance()
    {
        if(employeeService == null) {
            synchronized (EmployeeService.class) {
                if (employeeService == null)
                    employeeService = new EmployeeService();
            }
        }
        return employeeService;
    }
}
