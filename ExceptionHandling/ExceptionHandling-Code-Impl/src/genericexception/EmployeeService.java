package genericexception;

public class EmployeeService {

    public void getEmployeeDetails(String employeeId) {

        int id = Integer.parseInt(employeeId);

        if (id != 101) {
            throw new IllegalArgumentException(
                    "Employee does not exist"
            );
        }

        System.out.println("Employee details retrieved successfully");
    }
}