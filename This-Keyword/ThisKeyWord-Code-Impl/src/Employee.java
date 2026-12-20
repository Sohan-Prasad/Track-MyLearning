class Employee {

    int employeeId;
    String employeeName;

    Employee(int employeeId, String employeeName) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    void displayDetails() {

        System.out.println("Employee ID: " + this.employeeId);
        System.out.println("Employee Name: " + this.employeeName);
    }
}
