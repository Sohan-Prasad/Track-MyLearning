package entity;

import java.io.Serializable;

public class EmployeeService implements Serializable,Cloneable {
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

    public Object clone() throws CloneNotSupportedException {
       return super.clone();
    }
}
