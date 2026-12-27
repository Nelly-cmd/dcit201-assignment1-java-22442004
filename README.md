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