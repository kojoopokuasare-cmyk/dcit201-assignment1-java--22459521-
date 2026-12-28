# dcit201-assignment1-java--22459521-

Name: Fred Opoku-Asare
Student ID: 22459521
Repository: https://github.com/<kojoopokuasare-cmyk>/dcit201-assignment1-java-<22459521>

## Question 1: Encapsulation (Mobile Money Wallet)

### How to run the code

    cd Question1
    javac MoMoWallet.java WalletTest.java
    java WalletTest

### Output

```
Valid deposit of 8000: SUCCESS
Invalid deposit of -50: REJECTED
Withdraw 100 with wrong PIN: REJECTED
Withdraw 1000 with correct PIN: SUCCESS
Transfer 500 from Ama to Kofi: SUCCESS
Kofi withdraws 900 (more than balance): REJECTED
Ama withdraws 4000 (breaks daily limit): REJECTED
Ama changes PIN from 2134 to 4321: SUCCESS
Invalid phone number caught: Phone number must be 10 digits starting with 0

Ama Mensah (024****567): GHS 6500.00
Transactions: 3
Kofi Boateng (020****543): GHS 500.00
Transactions: 1
```

### Why there is no setBalance() or getPin()

There is no `setBalance()` because the balance should only change through real transactions. `deposit()`, `withdraw()` and `transfer()` check the rules first and count each successful transaction. A setter would let any code set any balance and skip those checks.

There is no `getPin()` because the PIN is a secret. Other code never needs to read it. It only passes a PIN in, and the class checks whether it matches.

If `balance` were public, any code could write `wallet.balance = 1000000;` or make it negative. That would bypass the PIN, the daily limit and the transaction count, so the records could no longer be trusted.

## Question 2: Inheritance (Transport Fares)

### How to run the code

```
cd Question2
javac *.java
java VehicleTest
```

### Output

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
Fare for 20 km: GHS 19.00

Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00

Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GT-1357-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```

### Class hierarchy

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Overriding getRegistrationNumber() in Taxi

Compiler error:

```
Taxi.java:21: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, so no subclass can override it. This guarantees every vehicle reports its registration number the same way. I removed the method after the test.

## Question 3: Polymorphism (Staff Payroll)

### How to run the code

```
cd Question3
javac *.java
java PayrollTest
```

### Output

```
S001 | Ama Mensah | Salaried | GHS 4500.00
H002 | Kofi Boateng | Hourly | GHS 3500.00
C003 | Efua Owusu | Commission | GHS 3500.00
I004 | Yaw Asante | Intern | GHS 1200.00

Total payroll: GHS 12700.00
Bonus for Ama Mensah (10%): GHS 450.00
Bonus for Ama Mensah (15%): GHS 675.00

Ama Mensah is on a fixed amount
Kofi Boateng worked 170.0 hours
Efua Owusu sold GHS 30000.00
Yaw Asante is on a fixed amount
```

### Compile-time and run-time polymorphism

- **Compile-time:** the two `calculateBonus()` methods are overloaded. The compiler picks one from the arguments given.
- **Run-time:** the subclasses override `calculatePay()` and `getRole()`. Java picks the version when the program runs, based on the actual object.

### Why each employee prints the correct role

The array type `Employee[]` only decides which methods can be called. Each element still refers to its real object, such as an `Intern`. When `toString()` calls `getRole()`, Java uses dynamic method dispatch to run that object's own version.

## Question 4: Abstraction (Student Notification Service)

### How to run the code

```
cd Question4
javac *.java
java NotificationTest
```

### Output

```
SMS to 0241234567: Lectures start on Monday. (Cost: GHS 0.05)
Email to ama@st.ug.edu.gh: Your course registration is no... (Cost: GHS 0.00)
Push to tok_a1b2c3d4e5: New quiz posted on Sakai. (Cost: GHS 0.00)
FAILED: invalid SMS recipient 12345
SMS to 0209876543: Dear student, the mid-semester... (Cost: GHS 0.10)

Total cost: GHS 0.15

SMS to 0241234567 scheduled for 2027-01-11 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 09:00
SMS to 0209876543 scheduled for 2027-01-11 09:00
```

### Trying new Notification

Compiler error:

```
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

`Notification` is abstract: `getChannel()`, `isValidRecipient()` and `getCost()` have no bodies, so Java does not allow an object of it to be created directly. I removed the line after the test.

### Abstract class vs interface

`Notification` is an abstract class because all channels share state (`recipient`, `message`) and code (the getters and `send()`), and every channel is a kind of notification.

`Schedulable` is an interface because it is only an ability that some channels have. SMS and email can be scheduled but push cannot, and a class can implement an interface while still extending `Notification`.

*I used AI tools to review the code to make sure there were no issues.*
