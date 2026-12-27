# DCIT 201 Assignment 1: OOP Principles in Java

- **Name:** JOSEPH SACKEY
- **Student ID:** 22471518
- **Repository:** https://github.com/joesackey246/dcit201-assignment1-java--22471518-

## Question 1: Encapsulation
### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```
### Output
```
Deposit 8000: true
Deposit -50: falseWithdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to null: false
Transfer to self: false
Kofi withdraws more than balance: false
Withdraw over daily limit: false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN: true
Old PIN after change: false
New PIN after change: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's transactions: 4
Kofi's transactions: 1
Ama Mensah (024****567): GHS 7190.00
Kofi Boateng (020****543): GHS 300.00
```

### Why there is no setBalance() and no getPin()
A `setBalance()` would let any code set the balance to any value, skipping the PIN check, the balance check, the daily limit and the transaction count. A `getPin()` would let any code read the PIN and then use it to withdraw money. The class only needs to check a PIN, never to hand it out.

If `balance` were public, code could write `wallet.balance = 1000000;` or `wallet.balance = -500;`. Money could be created or lost with no record, and the wallet could reach an invalid state.

## Question 2: Inheritance
### How to run
```
cd q2-inheritance
javac *.java
java VehicleTest
```
### Output
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GT-1357-24 | Capacity: 33 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Class hierarchy
```
Vehicle
|-- Trotro
|-- Taxi
`-- IntercityBus
    `-- VipBus
```
### Overriding getRegistrationNumber() in Taxi
```
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```
`getRegistrationNumber()` is declared `final` in `Vehicle`, so no subclass can override it. This guarantees that every vehicle reports the registration number it was created with.

## Question 3: Polymorphism
### How to run
```
cd q3-polymorphism
javac *.java
java PayrollTest
```
### Output
```
S001 | Akosua Owusu | Salaried | GHS 4500.00
H001 | Yaw Asante | Hourly | GHS 3500.00
C001 | Efua Darko | Commission | GHS 3500.00
I001 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 12700.00
Default bonus: GHS 450.00
15% bonus: GHS 675.00
Akosua Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Efua Darko sold GHS 30000.00
Kwame Addo is on a fixed amount
```

### Compile-time and run-time polymorphism
**Compile-time (overloading):** `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)` in `Payroll`. The compiler picks one from the arguments.

**Run-time (overriding):** `calculatePay()` and `getRole()` overridden in the subclasses, and called through `Employee` references in `toString()` and `totalPayroll()`.

### Why each employee prints the correct role
The array type `Employee[]` only limits which methods the compiler lets us call. Each element is still an object of its own class, and Java chooses the overridden method from the object's actual class while the program runs (dynamic method dispatch). So `getRole()` on an `Intern` returns "Intern".

## Question 4: Abstraction
### How to run
```
cd q4-abstraction
javac *.java
java NotificationTest
```
### Output
```
SMS to 0241234567: Lab is at 2pm. (GHS 0.05)
SMS to 0209876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (GHS 0.10)
FAILED: invalid SMS recipient: 12345
Email to ama@example.com: Your assignment marks have bee... (GHS 0.00)
Push to tok_abc12345: Class cancelled today. (GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
Email to ama@example.com scheduled for 2027-01-15 09:00
```

### Creating a Notification directly
```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("x", "y");
                         ^
1 error
```
`Notification` is abstract: `getChannel()`, `isValidRecipient()` and `getCost()` have no bodies, so Java does not allow an object of it to be created.

### Why an abstract class, and why an interface
`Notification` is an abstract class because all channels share state (`recipient`, `message`) and behaviour (the constructor, getters and `send()`), while some details differ. An interface cannot hold those instance fields or a `final` method.

`Schedulable` is an interface because it is an optional ability, not a kind of notification. SMS and email have it and push does not. A class can extend only one class but can implement many interfaces.

## Use of AI tools
I used an AI tool (Claude) to assist write and explain errors that occured during the compilation of the Java code .

