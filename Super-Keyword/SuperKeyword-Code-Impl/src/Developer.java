public class Developer extends User {

    String name = "Developer Account";
    String programmingLanguage;
    int experience;

    public Developer(String name, String email, String role,
                     String programmingLanguage, int experience) {
        super(name, email, role);
       this.programmingLanguage = programmingLanguage;
        this.experience = experience;
        System.out.println("Developer constructor executed.");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Developer Name: " + super.name);
        System.out.println("Child Class Name: " + this.name);
        System.out.println("Programming Language: " + programmingLanguage);
        System.out.println("Experience: " + experience + " years");

    }

}