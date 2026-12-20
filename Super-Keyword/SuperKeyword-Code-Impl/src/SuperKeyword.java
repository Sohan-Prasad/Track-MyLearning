
public class SuperKeyword {
    public static void main(String[] args) {

        Developer developer = new Developer(
                "Sohan",
                "sohan@gmail.com",
                "Software Engineer",
                "Java",
                2
        );

        System.out.println("\n----- DEVELOPER DETAILS -----");

        developer.displayDetails();
    }
}