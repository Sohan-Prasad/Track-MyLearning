package hybridinheritance;

class User {

    void login() {
        System.out.println(this.getClass().getSimpleName()+", logged in");
    }
}
