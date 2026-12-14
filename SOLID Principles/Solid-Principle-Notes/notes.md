#### **SOLID Principle:**



**1. Before SOLID:** Code is tightly coupled, difficult to maintain, difficult to test, and changes in one class can affect multiple parts of the application. Classes often have multiple responsibilities.
**2. After SOLID:** Code becomes loosely coupled, modular, reusable, and easier to maintain and test. Each class has a clear responsibility, and changes can be made with minimal impact on other components.



**S-> Single Responsibility**

**O-> Open Closed Principle
L-> Liskov Substitution Principle
I-> Interface Segregation Principle
D-> Dependency Inversion Principle**


**======================================
Single Responsibility:** 
---

**========================================================
1. One Class, One Responsibility:** A class should have only one responsibility or job to perform instead of handling multiple unrelated tasks.

**2. One Reason to Change:** A class should have only one reason to change, meaning modifications related to different functionalities should be handled by separate classes.

**3. Easy Maintenance:** By separating responsibilities into different classes, the code becomes easier to understand, test, debug, and maintain without affecting other functionalities.



Example Code: 



// Job 1: Only handles database work

public class UserRepository {

&#x20;   public void save(String email) {

&#x20;       System.out.println("Saving " + email + " to database");

&#x20;   }

}



// Job 2: Only handles email work

public class EmailService {

&#x20;   public void sendWelcomeEmail(String email) {

&#x20;       System.out.println("Sending welcome email to " + email);

&#x20;   }

}



// Coordinates the two classes

public class UserService {

&#x20;   private final UserRepository userRepository = new UserRepository();

&#x20;   private final EmailService emailService = new EmailService();



&#x20;   public void register(String email) {

&#x20;       userRepository.save(email);

&#x20;       emailService.sendWelcomeEmail(email);

&#x20;   }

}



+----------------------+

|     UserService      |

+----------------------+

| - userRepository     |

| - emailService       |

+----------------------+

| + register(email)    |

+----------------------+

&#x20;      |          |

&#x20;      | uses     | uses

&#x20;      v          v

+------------------+   +------------------+

|  UserRepository  |   |   EmailService   |

+------------------+   +------------------+

| + save(email)    |   | + sendWelcome    |

|                  |   |   Email(email)   |

+------------------+   +------------------+



==========================================================

##### **Open Closed Principle**

**===========================================================**


**1. Open for Extension:** A class should allow new functionalities to be added without modifying its existing code.

**2. Closed for Modification:** Once the existing code is tested and working, we should avoid changing it whenever new requirements arise.

**3. Easy Scalability:** New features can be introduced by using interfaces, inheritance, or abstraction without affecting existing functionality.



**Example Code:**



**// Abstraction (Closed for modification)**

**public interface PaymentMethod {**

&#x20;   **void pay(double amount);**

**}**



**// Extension 1**

**public class CreditCardPayment implements PaymentMethod {**

&#x20;   **@Override**

&#x20;   **public void pay(double amount) {**

&#x20;       **System.out.println("Paid $" + amount + " via Credit Card");**

&#x20;   **}**

**}**



**// Extension 2**

**public class UpiPayment implements PaymentMethod {**

&#x20;   **@Override**

&#x20;   **public void pay(double amount) {**

&#x20;       **System.out.println("Paid $" + amount + " via UPI");**

&#x20;   **}**

**}**



**// Extension 3: Added later without touching existing code**

**public class PayPalPayment implements PaymentMethod {**

&#x20;   **@Override**

&#x20;   **public void pay(double amount) {**

&#x20;       **System.out.println("Paid $" + amount + " via PayPal");**

&#x20;   **}**

**}**



**// Never needs to change when new payment methods are added**

**public class PaymentService {**

&#x20;   **public void processPayment(PaymentMethod paymentMethod, double amount) {**

&#x20;       **paymentMethod.pay(amount);**

&#x20;   **}**

**}**



              +--------------------------+

&#x20;             |      PaymentMethod       |

&#x20;             +--------------------------+

&#x20;             | + pay(amount: double)     |

&#x20;             +--------------------------+

&#x20;                        ^

&#x20;                        | implements

&#x20;         +--------------+--------------+

&#x20;         |              |              |

&#x20;         |              |              |

+------------------+ +----------------+ +------------------+

| CreditCardPayment| |  UpiPayment    | | PayPalPayment    |

+------------------+ +----------------+ +------------------+

| + pay(amount)    | | + pay(amount)  | | + pay(amount)    |

+------------------+ +----------------+ +------------------+





&#x20;             +-----------------------------+

&#x20;             |       PaymentService        |

&#x20;             +-----------------------------+

&#x20;             | + processPayment(           |

&#x20;             |   paymentMethod, amount)    |

&#x20;             +-----------------------------+

&#x20;                        |

&#x20;                        | uses

&#x20;                        v

&#x20;                 PaymentMethod









