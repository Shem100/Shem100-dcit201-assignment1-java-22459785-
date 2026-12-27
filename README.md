#Agyekum Michael Shem
##22459785
### https://github.com/Shem100/Shem100-dcit201-assignment1-java-22459785-.git

DCIT 201 â€“ Assignment 1: Object-Oriented Programming Principles in Java

### **Name:** AGYEKUM MICHEAL SHEM
### **Student ID:** 22459785 
**Public GitHub repository:** [Paste your repository URL here]

This repository contains my solutions to the four questions in the DCIT 201 Programming I assignment. I have kept the programs in separate folders so that each question can be compiled and tested independently.

## How to run the questions

Open a terminal in the folder for the question you want to test. Compile the Java files and run the test class as shown below. Java 16 or later is required because Question 3 and Question 4 use pattern matching with `instanceof`.

### Question 1 - Encapsulation


**What the program demonstrates:** It creates two mobile money wallets and tests deposits, withdrawals, transfers, PIN changes and invalid phone numbers. It also prints the wallet balances at the end.

**Sample output:**

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer to Kojo: true
Withdrawal above balance: false
Withdrawal above daily limit: false
Change PIN: true
Invalid phone caught: Phone number must be 10 digits and start with 0.

Final wallets:
Ama Mensah (024****567): GHS 6800.00
Kojo Asare (020****321): GHS 700.00
Ama transactions: 4
Kojo transactions: 1
```

**Why there is no `setBalance()` or `getPin()`:** The wallet controls its balance through deposit, withdrawal and transfer methods. If anyone could call `setBalance()`, they could enter an unrealistic amount or bypass the daily withdrawal rule. A `getPin()` method would expose a private security detail. Keeping these fields private helps protect the owner's money and PIN.

**What could go wrong if `balance` were public?** Other code could change the balance directly, including setting it to a negative amount or adding money without a deposit. This would bypass the checks in the wallet methods and make the balance unreliable.

### Question 2 - Inheritance



**What the program demonstrates:** It stores a Trotro, Taxi, IntercityBus and VipBus in one `Vehicle[]` array. Each object supplies its own details and fare calculation.

**Sample output:**
```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
20 km fare: GHS 21.00

Reg: GT-5678-25 | Capacity: 4 | A/C: Yes
20 km fare: GHS 48.00

Reg: GW-2468-24 | Capacity: 50 | Company: Intercity STC
20 km fare: GHS 55.00

Reg: GV-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
20 km fare: GHS 105.00
```

**Class hierarchy:**
```text
                 Vehicle
                /   |    \
          Trotro  Taxi  IntercityBus
                            |
                          VipBus
```

**Why `getRegistrationNumber()` cannot be overridden in `Taxi`:** The method is declared `final` in `Vehicle`. Java does not allow a subclass to override a final method. If I add this method to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "Taxi registration";
}
```

the compiler reports an error similar to:

```text
getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final
```

The `final` keyword protects the method from being changed in subclasses.

### Question 3 - Polymorphism


**What the program demonstrates:** It places salaried staff, hourly staff, commission staff and an intern in one `Employee[]` array. The program calculates each person's pay and then adds all payments together.

**Sample output:**
```text
ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00
Ama Mensah receives a fixed monthly salary.
ID: ST002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 5250.00
Kojo Asare worked 170.0 hours.
ID: ST003 | Name: Esi Boateng | Role: Commission | Pay: GHS 2500.00
Esi Boateng recorded sales of GHS 10000.00.
ID: ST004 | Name: Yaw Owusu | Role: Intern | Pay: GHS 1200.00
Yaw Owusu receives a fixed stipend.

Total payroll: GHS 13950.00
10% bonus for Ama Mensah: GHS 500.00
15% bonus for Ama Mensah: GHS 750.00
```

**Compile-time polymorphism:** The two `calculateBonus()` methods demonstrate compile-time polymorphism. They have the same name but different parameter lists, so Java selects the correct version based on the arguments.

**Run-time polymorphism:** The overridden `calculatePay()` and `getRole()` methods demonstrate run-time polymorphism. The actual object determines which version runs.

**Why the correct role appears in an `Employee[]` array:** The array stores references using the parent type, `Employee`, but each reference points to an actual subclass object. When `toString()` calls `getRole()` and `calculatePay()`, Java uses the overridden methods belonging to that actual object. This is why an hourly employee is displayed as Hourly and an intern as Intern.

### Question 4 - Abstraction



**What the program demonstrates:** The service stores different notification types in one `List<Notification>`. It sends each notification, calculates the cost of valid notifications and schedules only valid notifications that support scheduling.

**Sample output:**
```text
Sending notifications:
SMS sent to 0241234567: "Hello Ama, this is a reminder ..." | Cost: GHS 0.05
Email sent to student@example.com: "Your assignment has been recei..." | Cost: GHS 0.00
Push notification sent to tok_123456789: "You have a new notice from the..." | Cost: GHS 0.00
Failed: invalid SMS recipient (12345).
SMS sent to 0207654321: "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA..." | Cost: GHS 0.10

Total cost of valid notifications: GHS 0.15

Scheduling valid notifications:
SMS to 0241234567 scheduled for 2026-12-27 09:00.
Email to student@example.com scheduled for 2026-12-27 09:00.
SMS to 0207654321 scheduled for 2026-12-27 09:00.
```

**Why `Notification` is abstract:** `Notification` represents the general idea of sending a notice. It defines what every notification must provide, but it does not represent one particular delivery channel. Therefore, it should not be created directly. The actual SMS, email and push classes provide the channel-specific behaviour.

Trying to write this in `main()`:

```java
Notification n = new Notification("recipient", "message");
```

causes a compiler error similar to:

```text
Notification is abstract; cannot be instantiated
```

**Why `Schedulable` is an interface:** Scheduling is an ability that some notification types provide. SMS and email support it, while push notifications in this assignment do not. An interface allows the classes that need this ability to implement it without forcing every notification type to support scheduling.

## AI-use statement

I used ChatGPT as a learning and coding-support tool. I reviewed the code and should be able to explain how each class, method and test works.

