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