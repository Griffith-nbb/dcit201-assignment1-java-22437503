# DCIT 201 Assignment 1 - Java

**Name:** Griffith Nana Baffour Berko

**Student ID:** 22437503

**Repository:** https://github.com/Griffith-nbb/dcit201-assignment1-java-22437503

## AI use
I used Claude (an AI tool) to guide me through setting up GitHub
, and to explain the assignment.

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
Deposit -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 1000 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Kofi withdraws more than balance: false
Break daily limit: false
Change PIN with wrong old PIN: false
Change PIN: true
Withdraw with old PIN: false
Withdraw with new PIN: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's transactions: 4
Kofi's transactions: 1
Ama Mensah (024****567): GHS 6490.00
Kofi Boateng (020****543): GHS 1000.00
```

### Answer
There is no setBalance() because the balance should only change
through deposit, withdraw and transfer, which check the rules first.
There is no getPin() because the PIN is secret and other code never
needs to read it. If balance were public, any code could set it to
any value, even a negative one, skipping the PIN check, the daily
limit and the transaction count.


## Question 2: Inheritance

### How to run
```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output
```
Fare for 20 km: GHS 21.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-4321-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-8765-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Class hierarchy
```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

### Compiler error
```
Taxi.java:29: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```
getRegistrationNumber() is declared final in Vehicle, so no
subclass can override it. This stops a subclass from changing
how the registration number is returned.


## Question 3: Polymorphism

### How to run
```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output
```
Total payroll: GHS 11200.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
Ama Mensah is on a fixed amount
Kofi Boateng worked 170.0 hours
Esi Owusu sold GHS 10000.0
Yaw Asante is on a fixed amount
```

### Answer
Compile-time polymorphism: the two calculateBonus methods in
Payroll are overloaded. The compiler chooses one based on the
arguments given.

Run-time polymorphism: the subclasses override calculatePay()
and getRole(). Java chooses the method while the program runs.

Each employee prints the correct role even though the array is
Employee[] because Java uses the actual type of the object, not
the type of the array, when calling an overridden method.


## Question 4: Abstraction

### How to run
```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output
```
Email to ama@st.ug.edu.gh: Your results are now available... (GHS 0.00)
Push to tok_abc12345: Assignment due soon. (GHS 0.00)
FAILED: invalid recipient 12345
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

### Compiler error
```
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        new Notification("0241234567", "Test");
        ^
1 error
```
Notification is abstract, so Java cannot create an object from
it. It has abstract methods with no body, which only subclasses
provide.

Notification is an abstract class because all notifications share
fields and code, such as recipient, message and send().
Schedulable is an interface because it only describes an ability
that some notifications have (SMS and email, but not push).