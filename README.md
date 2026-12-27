# DCIT 201 Assignment 1: OOP Principles in Java

Name: PAOLO BUABENG ARHIN  
Student ID: 22460593  
Repository: https://github.com/YOUR_GITHUB_USERNAME/dcit201-assignment1-java-YOUR_STUDENT_ID

Java 16 or newer is needed (the code uses pattern matching with `instanceof`).

## Question 1

Run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Deposit 8000: true
Deposit -50: false
Withdraw 100, wrong PIN: false
Withdraw 500, correct PIN: true
Transfer 300 to Kofi: true
Transfer to self: false
Transfer to null: false
Kofi withdraws 1000 (more than balance): false
Withdraw 4500 (breaks daily limit): false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN, valid: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's transactions: 3
Kofi's transactions: 1
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (020****543): GHS 300.00
```

### Explanation

There is no `setBalance()` because money should only move through `deposit()`, `withdraw()` and `transfer()`. Each of them checks the rules first. A setter would let any code type in a new balance and skip every check.

There is no `getPin()` because nobody outside the wallet needs to see the PIN. The class only has to say whether a PIN someone typed is correct, and it does that itself.

If `balance` were public, any part of the program could write `wallet.balance = 1000000;` or make it negative. The daily limit and the PIN would mean nothing, the transaction count would be wrong, and it would be hard to trace which line changed the money.

## Question 2

Run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Vehicle: Reg: GR-1234-24 | Capacity: 15
Fare for 20 km: GHS 35.00
Trotro: Reg: GT-2345-23 | Capacity: 15 | Route: Madina to Circle
Fare for 20 km: GHS 19.00
Taxi: Reg: GW-3456-22 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Taxi: Reg: GE-4567-21 | Capacity: 4 | A/C: No
Fare for 20 km: GHS 40.00
IntercityBus: Reg: AS-5678-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
VipBus: Reg: GN-6789-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Explanation
Class hierarchy:

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

I added a `getRegistrationNumber()` method to `Taxi` and compiled. This is the error:

```
Taxi.java:23: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The method is declared `final` in `Vehicle`, which means no subclass is allowed to override it. This keeps the registration number behaving the same way for every vehicle. I removed the method afterwards.

## Question 3

Run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
S001 | Akosua Frimpong | Salaried | GHS 4500.00
S002 | Kwame Asante | Hourly | GHS 4375.00
S003 | Abena Ofori | Commission | GHS 3500.00
S004 | Yaw Darko | Intern | GHS 1200.00
Total payroll: GHS 13575.00
Default bonus for Akosua Frimpong: GHS 450.00
15% bonus for Akosua Frimpong: GHS 675.00
Akosua Frimpong is on a fixed amount.
Kwame Asante worked 170.0 hours.
Abena Ofori sold GHS 30000.00.
Yaw Darko is on a fixed amount.
S005 | Efua Sam | Hourly | GHS 4000.00
```

### Explanation

Compile-time polymorphism is the overloading in `Payroll`. There are two `calculateBonus` methods with different parameter lists, and the compiler picks one by looking at the arguments in the call.

Run-time polymorphism is the overriding of `calculatePay()` and `getRole()` in the subclasses. It shows up in `toString()`, in `totalPayroll()` and in the loops in `PayrollTest`.

Each employee prints the correct role even in an `Employee[]` because the array type only decides which methods I am allowed to call. The object itself decides which version runs. So when `toString()` calls `getRole()` on an `Intern`, Java runs the `Intern` version.

## Question 4

Run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lab moved to Friday. (cost GHS 0.05)
SMS to 0209876543: Dear student, registration for... (cost GHS 0.10)
Email to ama@st.ug.edu.gh: Your results are ready. (cost GHS 0.00)
FAILED: invalid Email recipient: kofi.example.com
Push to tok_abc123456: New notice on the portal. (cost GHS 0.00)
FAILED: invalid Push recipient: tok_1
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-05 09:00
SMS to 0209876543 scheduled for 2027-01-05 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-05 09:00
```

### Explanation

I put `new Notification("0241234567", "Hi")` in `main` and compiled. This is the error:

```
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

`Notification` is abstract, so Java will not create an object of it. It has methods with no body (`getChannel`, `isValidRecipient`, `getCost`), so a plain `Notification` would not know what to do when they are called. I removed the line afterwards.

`Notification` is an abstract class because every channel is a kind of notification and they all share fields, a constructor, getters and the `send()` method. An interface cannot hold those instance fields or a constructor. `Schedulable` is an interface because it only describes an ability. SMS and email have it, push does not, and a class can add it on top of the class it already extends.

## Use of AI

I used Claude, an AI tool made by Anthropic. It showed and explained to me how to go about the work through brainstorming as well as explaining error messages, the test programs and the first draft of this README.
