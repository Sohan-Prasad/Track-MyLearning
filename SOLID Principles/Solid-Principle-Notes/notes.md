# SOLID Principles

* **Before SOLID:** Code is tightly coupled, difficult to maintain, and hard to test. Changes in one class can affect multiple parts of the application, and classes often handle multiple unrelated responsibilities.
* **After SOLID:** Code becomes loosely coupled, modular, reusable, and easier to maintain and test. Each class has a clear responsibility, allowing changes to be made with minimal impact on other components.

* **S** → Single Responsibility Principle (SRP)
* **O** → Open/Closed Principle (OCP)
* **L** → Liskov Substitution Principle (LSP)
* **I** → Interface Segregation Principle (ISP)
* **D** → Dependency Inversion Principle (DIP)

---

## Single Responsibility Principle (SRP)

1. **One Class, One Responsibility:** A class should have only one responsibility or job to perform instead of handling multiple unrelated tasks.
2. **One Reason to Change:** A class should have only one reason to change, meaning modifications related to different functionalities should be handled by separate classes.
3. **Easy Maintenance:** By separating responsibilities into different classes, the code becomes easier to understand, test, debug, and maintain without affecting other functionalities.

### Example Code

```java
// Job 1: Only handles database work
public class UserRepository {
    public void save(String email) {
        System.out.println("Saving " + email + " to database");
    }
}

// Job 2: Only handles email work
public class EmailService {
    public void sendWelcomeEmail(String email) {
        System.out.println("Sending welcome email to " + email);
    }
}

// Coordinates the two classes
public class UserService {
    private final UserRepository userRepository = new UserRepository();
    private final EmailService emailService = new EmailService();

    public void register(String email) {
        userRepository.save(email);
        emailService.sendWelcomeEmail(email);
    }
}
```

### UML Class Diagram

```text
+----------------------+
|     UserService      |
+----------------------+
| - userRepository     |
| - emailService       |
+----------------------+
| + register(email)    |
+----------------------+
      |          |
 uses |          | uses
      v          v
+------------------+   +------------------+
|  UserRepository  |   |   EmailService   |
+------------------+   +------------------+
| + save(email)    |   | + sendWelcome    |
|                  |   |   Email(email)   |
+------------------+   +------------------+
```

---

## Open/Closed Principle (OCP)

1. **Open for Extension:** A class should allow new functionalities to be added without modifying its existing code.
2. **Closed for Modification:** Once existing code is tested and working, avoid changing it whenever new requirements arise.
3. **Easy Scalability:** New features can be introduced using interfaces, inheritance, or abstraction without affecting existing functionality.

### Example Code

```java
// Abstraction (Closed for modification)
public interface PaymentMethod {
    void pay(double amount);
}

// Extension 1
public class CreditCardPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " via Credit Card");
    }
}

// Extension 2
public class UpiPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " via UPI");
    }
}

// Extension 3: Added later without touching existing code
public class PayPalPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " via PayPal");
    }
}

// Never needs to change when new payment methods are added
public class PaymentService {
    public void processPayment(PaymentMethod paymentMethod, double amount) {
        paymentMethod.pay(amount);
    }
}
```

### UML Class Diagram

```text
                +--------------------------+
                |      <<interface>>       |
                |      PaymentMethod       |
                +--------------------------+
                | + pay(amount: double)    |
                +--------------------------+
                             ^
                             | implements
        +--------------------+--------------------+
        |                    |                    |
+-------------------+ +---------------+ +-------------------+
| CreditCardPayment | |  UpiPayment   | |   PayPalPayment   |
+-------------------+ +---------------+ +-------------------+
| + pay(amount)     | | + pay(amount) | | + pay(amount)     |
+-------------------+ +---------------+ +-------------------+

+-------------------------------------+
|           PaymentService            |
+-------------------------------------+
| + processPayment(                   |
|     paymentMethod, amount)          |
+-------------------------------------+
                  |
                  | uses
                  v
           PaymentMethod
```
