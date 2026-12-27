# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

**Full name:** NANCY OYEDI TEYE  
**Student ID:** 22480154  
**Public repository:** https://github.com/Oyedi/dcit201-assignment-java-22480154.git


## Requirements

- Java JDK 16 or later is recommended because Question 3 and Question 4 use pattern matching with `instanceof`.
- Each question is independent. Open a terminal in the relevant question folder before running its commands.
- Compile and run with `javac *.java` followed by the test class command shown below.
- The `.gitignore` file excludes compiled `.class` files.

## Question 1: Encapsulation (Mobile Money Wallet)

### Files
`MoMoWallet.java`, `WalletTest.java`

### How to run
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```text
Valid deposit: true
Invalid deposit: false
Withdrawal with wrong PIN: false
Successful withdrawal: true
Transfer to Kojo: true
Withdrawal above balance: false
Withdrawal exceeding daily limit: false
Change PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0.

Final wallets:
Ama Mensah (024****567): GHS 5500.00
Kojo Asare (055****543): GHS 1000.00
```

### In your README

**Why is there no `setBalance()` and no `getPin()`?**  
There is no `setBalance()` because the balance should only change through controlled operations such as `deposit()`, `withdraw()` and `transfer()`. These methods validate amounts, PINs, available funds and the daily withdrawal limit before changing the balance. There is no `getPin()` because a PIN is confidential authentication information. Returning it would expose the wallet's security credential to other classes.

**What could go wrong if `balance` were public?**  
Any other class could change the balance directly without depositing or withdrawing through the wallet's validation rules. For example, code could set the balance to a negative value or increase it without a real deposit. This would make the wallet insecure and its records unreliable.

## Question 2: Inheritance (Transport Fares)

### Files
`Vehicle.java`, `Trotro.java`, `Taxi.java`, `IntercityBus.java`, `VipBus.java`, `VehicleTest.java`

### How to run
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output
```text
Reg: GR-2000-26 | Capacity: 18 | Route: Madina to Legon
20 km fare: GHS 19.00

Reg: GR-3000-26 | Capacity: 4 | A/C: Yes
20 km fare: GHS 45.60

Reg: GR-4000-26 | Capacity: 45 | Company: City Express
20 km fare: GHS 50.00

Reg: GR-5000-26 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
20 km fare: GHS 90.00
```

### In your README

**Class hierarchy**
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**Attempt to override `getRegistrationNumber()` in `Taxi`**  
The method is declared `final` in `Vehicle`, so a subclass is not allowed to override it. A test subclass that attempts the override produces this compiler error:

```text
OverrideAttempt.java:3: error: getRegistrationNumber() in OverrideAttempt cannot override getRegistrationNumber() in Vehicle
    @Override public String getRegistrationNumber() { return "changed"; }
                            ^
  overridden method is final
1 error
```

The `final` keyword prevents subclasses from changing the implementation of `getRegistrationNumber()`. This protects the registration number accessor from being overridden.

## Question 3: Polymorphism (Staff Payroll)

### Files
`Employee.java`, `HourlyEmployee.java`, `CommissionEmployee.java`, `Intern.java`, `Payroll.java`, `PayrollTest.java`

### How to run
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output
```text
ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00
Ama Mensah is on a fixed amount.
ID: ST002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 3650.00
Kojo Asare worked 175.0 hours.
ID: ST003 | Name: Esi Boateng | Role: Commission | Pay: GHS 3000.00
Esi Boateng sold GHS 10000.00.
ID: ST004 | Name: Yaw Owusu | Role: Intern | Pay: GHS 1200.00
Yaw Owusu is on a fixed amount.
Total payroll: GHS 12850.00
10% bonus for Ama: GHS 500.00
15% bonus for Ama: GHS 750.00
```

### In your README

**Which parts show compile-time polymorphism and which show run-time polymorphism?**  
Compile-time polymorphism is shown by the two overloaded `calculateBonus()` methods in `Payroll`. The compiler selects the method based on whether one or two arguments are supplied. Run-time polymorphism is shown when subclass objects override methods such as `calculatePay()` and `getRole()`. The version that runs depends on the actual object.

**Why does each employee print the correct role even though the array type is `Employee[]`?**  
The array stores references of type `Employee`, but each reference points to an actual object that may be an `HourlyEmployee`, `CommissionEmployee` or `Intern`. When `toString()` calls `getRole()` and `calculatePay()`, Java uses dynamic method dispatch to run the overridden methods belonging to the actual object's class. Therefore, each employee displays its own role and pay.

## Question 4: Abstraction (Student Notification Service)

### Files
`Notification.java`, `Schedulable.java`, `SmsNotification.java`, `EmailNotification.java`, `PushNotification.java`, `NotificationService.java`, `NotificationTest.java`

### How to run
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output
```text
Sending notifications:
Channel: SMS | Recipient: 0241234567 | Message: Your registration is confirmed... | Cost: GHS 0.05
Channel: Email | Recipient: student@example.com | Message: Your course materials are read... | Cost: GHS 0.00
Channel: App push | Recipient: tok_1234567890 | Message: You have a new notice. | Cost: GHS 0.00
FAILED: Invalid recipient for SMS.
Channel: SMS | Recipient: 0551234567 | Message: This is a longer SMS message t... | Cost: GHS 0.10
Total cost: GHS 0.15

Scheduling notifications:
SMS to 0241234567 scheduled for 2027-01-05 09:00
Email to student@example.com scheduled for 2027-01-05 09:00
SMS to 0551234567 scheduled for 2027-01-05 09:00
```

### In your README

**Attempt `new Notification(...)` in `main` and explain the compiler error.**  
`Notification` is abstract, so Java does not allow a direct object to be created from it. The attempted statement produces this compiler error:

```text
AbstractAttempt.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("x", "y");
                         ^
1 error
```

An object must instead be created from a concrete subclass such as `SmsNotification`, `EmailNotification` or `PushNotification`, which supplies implementations of the abstract methods.

**Why is `Notification` an abstract class while `Schedulable` is an interface?**  
`Notification` is an abstract class because all notification types share state (`recipient` and `message`), a constructor, getters and a common `send()` implementation, while each channel supplies its own channel name, recipient validation and cost. `Schedulable` is an interface because it describes an ability that some notification types support. SMS and email can be scheduled, while push notifications are not required to support scheduling.

## Suggested Git commit history

Make commits as you complete the work. The assignment requires at least five commits. For example:

1. `Initialise repository and add README and gitignore`
2. `Q1: implement wallet encapsulation and tests`
3. `Q2: add vehicle inheritance and fare calculations`
4. `Q3: implement employee payroll polymorphism`
5. `Q4: add notification abstraction and scheduling`
6. `Update README with test outputs and explanations`

## Final submission checklist

- [ ] Replace all name and student ID placeholders in every Java file and this README.
- [ ] Create a **public** GitHub repository named `dcit201-assignment1-java-[YOUR STUDENT ID]`.
- [ ] Push all four question folders, this README and `.gitignore` to the repository.
- [ ] Make at least five commits with clear messages.
- [ ] Open the repository in a private/incognito browser window to confirm that it is public.
- [ ] On GitHub, select **Code**, then **Download ZIP**.
- [ ] Open the downloaded ZIP and check that it contains `README.md` and all four question folders.
- [ ] Upload that ZIP file to Sakai before the deadline.
