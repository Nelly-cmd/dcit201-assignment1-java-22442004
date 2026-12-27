# dcit201-assignment1-java-22442004
# Name: Nelson Amoako Yeboah
# Question 1: Encapsulation
Valid deposit (6000): true
Invalid deposit (-50): false
Withdraw wrong PIN: false
Withdraw 500 (valid): true
Transfer to null: false
Transfer to self: false
Transfer 1000 to Kwame: true
Withdraw larger than balance: false
Withdraw over daily limit: false
Change PIN (wrong old): false
Change PIN (invalid new): false
Change PIN (valid): true
Caught invalid phone: Phone number must be 10 digits starting with 0.
--- Final Wallets ---
Nelson Yeboah (024****567): GHS 4500.00 | Txns: 3
Kwame Boateng (020****543): GHS 1000.00 | Txns: 1


# Question 2: Inheritance
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
Fare for 20 km: GHS 19.00

Reg: GW-4510-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: GT-8821-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 55.00

Reg: GE-9901-25 | Capacity: 32 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
Taxi.java:26: error: getRegistrationNumber() in Taxi cannot override 
### Class Hierarchy
Vehicle
Trotro
Taxi
IntercityBus
VipBusgetRegistrationNumber() in Vehicle
public String getRegistrationNumber() 
              ^
  overridden method is final
1 error
Explanation: getRegistrationNumber() is declared as final in Vehicle. In Java, a final method cannot be overridden by any subclass. This prevents subclasses like Taxi from altering a vehicle's unique registration number, ensuring the identity returned is always consistent with what was set when the object was created.
### Question 3: Polymorphism (`q3-polymorphism`)
#### Output
--- Staff List ---
STF-001 | Freda Adjoa | Salaried | GHS 4500.00
STF-002 | Kwabena Desmond | Hourly | GHS 4562.50
STF-003 | Mabel Pomaa | Commission | GHS 3200.00
STF-004 | Kofi Asante | Intern | GHS 1200.00

Total Payroll: GHS 13462.50
Default Bonus (10%) for Freda Adjoa: GHS 450.00
Custom Bonus (15%) for Freda Adjoa: GHS 675.00

--- Descriptions ---
Freda Adjoa is on a fixed amount.
Kwabena Desmond worked 175.0 hours.
Mabel Pomaa made GHS 15000.00 in sales.
Kofi Asante is on a fixed amount.
Compile-time polymorphism (method overloading): Shown in Payroll.java by the two calculateBonus methods—calculateBonus(Employee e) and calculateBonus(Employee e, double percent). They share the same name but have different parameter lists, so the Java compiler decides which one to call based on the arguments passed.

Run-time polymorphism (method overriding): Shown by calculatePay() and getRole() in Employee and its subclasses (HourlyEmployee, CommissionEmployee, and Intern). Even though the array type is Employee[], Java checks the actual object type at runtime and calls that subclass's overridden version of calculatePay() and getRole(). Because Employee.toString() calls getRole() and calculatePay() instead of reading fields directly, each employee prints its own role and calculated pay.

### Question 4: Abstraction
### Output
--- Sending All ---
[SMS] To: 0241234567 | Message: "Class moved to Room 204." | Cost: GHS 0.05
[SMS] To: 0209876543 | Message: "Reminder: DCIT 201 Assignment ..." | Cost: GHS 0.10
[Email] To: student@ug.edu.gh | Message: "Your lab report has been grade..." | Cost: GHS 0.00
[Push] To: tok_abc123456789 | Message: "New announcement posted on Sak..." | Cost: GHS 0.00
[Email] FAILED: Invalid recipient (invalid-email)
Total Cost: GHS 0.15

--- Scheduling All ---
[SMS] Scheduled to 0241234567 for 2026-11-15 09:00
[SMS] Scheduled to 0209876543 for 2026-11-15 09:00
[Email] Scheduled to student@ug.edu.gh for 2026-11-15 09:00
PS C:\Users\nelso\Desktop\dcit201-assignment1-java-22442004> 
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
Notification n = new Notification("0241234567", "Test");
1 error
Explanation: Explanation
Notification is an abstract class because it represents an incomplete general concept—it cannot be instantiated directly until a subclass implements its abstract methods (getChannel(), isValidRecipient(), getCost()). It is an abstract class rather than an interface because all notifications share state (recipient, message) and a common workflow (public final String send()). Schedulable is an interface because scheduling is an optional capability not shared by every notification type (PushNotification does not implement it).
## AI Tool Usage Statement
I used Gemini (Google's AI assistant) to help break down the assignment requirements, understand Git/GitHub and command-line workflows, troubleshoot VS Code Java language server errors, and review my Java code and terminal outputs for correctness. All code was compiled, tested, and verified on my own computer, and I can explain every line during the lab demo.