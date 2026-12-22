## Question 2: Inheritance (Transport Fares)

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
Fares for a 20.0 km trip
------------------------------
Reg: GR-0001-24 | Capacity: 10
Fare: GHS 35.00

Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare: GHS 19.00

Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
Fare: GHS 48.00

Reg: GR-5679-24 | Capacity: 4 | A/C: No
Fare: GHS 40.00

Reg: AS-2020-24 | Capacity: 60 | Company: OA Travel
Fare: GHS 80.00

Reg: AS-3030-24 | Capacity: 45 | Company: VIP Jeoun | Wi-Fi: Yes
Fare: GHS 120.00
```

### In my README

**Class hierarchy**

```
Vehicle
 |-- Trotro
 |-- Taxi
 |-- IntercityBus
      |-- VipBus
```

**Overriding getRegistrationNumber() in Taxi**

I added this method to Taxi:

```java
@Override
public String getRegistrationNumber() {
    return "HACKED";
}
```

The compiler gave this error:

```
Taxi.java:20: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

Explanation: in Vehicle, getRegistrationNumber() is declared `final`.
A final method cannot be overridden by any subclass. I did this on
purpose so that no vehicle type can change how its registration number
is read, which keeps that identifier trustworthy. The error is found at
compile time, so the program does not even build.

---
