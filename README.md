# DCIT 201 Assignment 1 - Java

**Name:** RICHMOND ODUMANYE 
**Student ID:** 22474236

**GitHub Repository:** https://github.com/richmondodumanye0-hub/dcit201-assignment1-java.git

## Question 1: Encapsulation

### How to Run
1. Open the terminal.
2. Enter the q1-encapsulation folder:
   `cd q1-encapsulation`
3. Compile the Java files:
   `javac *.java`
4. Run the test program:
   `java WalletTest`

### Output
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Withdrawal above balance: false
Withdrawal above daily limit: false
PIN changed: true
Invalid phone caught: Invalid phone number

Final wallet details:
Ama Mensah ('024****567'): GHS 3500.00
Kofi Asare ('055****543'): GHS 1500.00

### Explanation

**1. Why is there no setBalance() method?**

The balance is private, so it cannot be changed directly from outside the class. Deposits and withdrawals are used to control changes to the balance and protect the wallet.

**2. Why is there no getPin() method?**

The PIN is private and should remain confidential. Providing a getter would allow other classes to access the wallet's PIN.

**3. What would happen if balance were public?**

Other classes could change the balance directly without making a deposit or withdrawal. This could cause incorrect balances and make the wallet less secure.

## AI Tool Declaration

I used one of the AI tools to help me understand the assignment requirements and explain the concepts and error messages i got when i wrote my codes.

## Question 2: Inheritance (Transport Fares)

### Class Hierarchy

Vehicle
├── Trotro
├── Taxi
├── IntercityBus
└── VipBus

Taxi.java:29: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
^
overridden method is final
1 error
### Explanation

The getRegistrationNumber() method in Vehicle is declared as final. A final method cannot be overridden by a subclass. Therefore, Taxi cannot override this method.
### Output

Reg: GR-1111-24 | Capacity: 20 | Fare (20 km): GHS 40.00
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina | Fare (20 km): GHS 19.00
Reg: GW-4321-24 | Capacity: 4 | A/C: Yes | Fare (20 km): GHS 42.00
Reg: GT-8821-24 | Capacity: 45 | Company: STC | Fare (20 km): GHS 45.00
Reg: GE-9901-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes | Fare (20 km): GHS 75.00

## Question 3: Polymorphism

### Class Hierarchy

Employee
├── HourlyEmployee
├── CommissionEmployee
└── Intern

Payroll
└── Manages employee payments

PayrollTest
└── Tests the payroll system

### Program Output

STF-001 | Akosua Mensah | Salaried | Pay: GHS 4500.00
STF-002 | Kwesi Appiah | Hourly | Pay: GHS 4562.50
STF-003 | Esi Boateng | Commission | Pay: GHS 3200.00
STF-004 | Yaw Owusu | Intern | Pay: GHS 1200.00
Total Payroll: GHS 13462.50
Bonus (10%) for Kwesi Appiah: GHS 456.25
Bonus (15%) for Kwesi Appiah: GHS 684.38
Akosua Mensah is on a fixed amount.
Kwesi Appiah worked 175.0 hours.
Esi Boateng made GHS 15000.00 in sales.
Yaw Owusu is on a fixed amount.

### Compile-Time Polymorphism

Compile-time polymorphism occurs through method overloading. The calculateBonus() method has different parameter lists, allowing the program to choose the correct method based on the arguments supplied.

### Runtime Polymorphism

Runtime polymorphism occurs through method overriding. Each employee subclass provides its own implementation of methods such as calculatePay() and getRole(). Java selects the appropriate implementation based on the actual object type at runtime.

## Question 4: Abstraction

### Program Output

--- Sending All ---
[SMS] To: 0241234567 | Msg: "Mid-semester exam timetable is..." | Cost: GHS 0.05
[SMS] To: 0559876543 | Msg: "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA..." | Cost: GHS 0.10
[Email] To: student@ug.edu.gh | Msg: "Lab submission reminder for DC..." | Cost: GHS 0.00
[Push] To: tok_device98765 | Msg: "New announcement in Sakai." | Cost: GHS 0.00
[Email] FAILED: Invalid recipient 'invalid-email'
Total cost of valid notifications: GHS 0.15
--- Scheduling All ---
SMS scheduled for 2026-12-30 08:30 to 0241234567
SMS scheduled for 2026-12-30 08:30 to 0559876543
Email scheduled for 2026-12-30 08:30 to student@ug.edu.gh

### Why Notification Is Abstract

Notification is abstract because it provides common features for all notification types but should not be created directly. Each subclass provides its own implementation of the abstract methods.

### Abstract Class vs Interface

An abstract class can contain fields, constructors, concrete methods and abstract methods. An interface defines a contract that classes agree to implement. In this assignment, Notification is an abstract class, while Schedulable is an interface used by notifications that support scheduling.
