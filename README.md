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
