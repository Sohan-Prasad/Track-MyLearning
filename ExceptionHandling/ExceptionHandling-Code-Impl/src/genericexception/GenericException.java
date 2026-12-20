package genericexception;

public class GenericException {
    public void handleGenericException()
    {
        EmployeeService service = new EmployeeService();

        try {

            service.getEmployeeDetails("ABC");

        } catch (Exception e) {

            System.out.println("Something went wrong!");
            System.out.println("Error: " + e.getMessage());
        }
    }

}
