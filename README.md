## Goal
This project checks your ability to:
- write multiple classes with constructors and methods
- use an `ArrayList` to store objects
- search and update objects stored in a collection
- safely remove items from an ArrayList
- correctly update and share object state across classes

You will edit **only** these files:
- `src/main/java/Student.java`
- `src/main/java/Trip.java`
- `src/main/java/Payment.java`
- `src/main/java/TripRoster.java`
- `src/main/java/FrontOffice.java`

Do **not** edit test files or Gradle files.

---

## The Scenario
A teacher is organizing a field trip.

- A `Trip` has a destination, a cost per student, and a maximum capacity.
- A `Student` has a name and a total amount paid so far.
- A `TripRoster` uses an `ArrayList<Student>` to store students going on the trip.
- A `Payment` represents a payment attempt (student name + amount).
- The `FrontOffice` finalizes the trip only when **every student has paid enough**, generating a confirmation number.

---

## IMPORTANT ArrayList Safety Rule
You will need to remove a student from the roster.

**Do NOT remove from an ArrayList inside a for-each loop.**

Use one of these safe patterns:
1. Find the index in a loop, then remove after the loop.
2. Use an index-based loop and `break` immediately after removing.

You should never need iterators or advanced collection features.

---

## Class 1: Student

### Instance Variables (already declared)
- `name` (String)
- `paid` (double)

### Constructor
```java
public Student(String name)
```
#### When created:
- `name` is set from the parameter
- `paid` starts at `0.0`

### Methods
```java
public String getName()
public double getPaid()
public void addPayment(double amount)
```

#### Rules for addPayment(amount)
- `addPayment(amount)` adds the amount to `paid`
- Assume payments passed to this method are valid

## Class 2: Trip
### Instance Variables (already declared)
- `destination` (String)
- `costPerStudent` (double)
- `capacity` (int)

### Constructor
```java
public Trip(String destination, double costPerStudent, int capacity)
```

### Methods
```java
public String getDestination()
public double getCostPerStudent()
public int getCapacity()
```

## Class 3: Payment
### Instance Variables (already declared)
- `studentName` (String)
- `amount` (double)

### Constructor
```java
public Payment(String studentName, double amount)
```

### Methods
```java
public String getStudentName()
public double getAmount()
```

## Class 4: TripRoster
### Instance Variables (already declared)
- `roster` (ArrayList<Student>)
- `capacity` (int)

### Constructor
```java
public TripRoster(int capacity)
```

#### When created:
- `roster` starts as an empty `ArrayList<Student>`
- `capacity` is set from the parameter

### Methods
```java
public int getCount()
public String addStudent(String name)
public String removeStudent(String name)
public Student findStudent(String name)
public String applyPayment(Payment payment)
public double getTotalPaid()
public boolean allStudentsPaid(double costPerStudent)
public void clear()
```

#### Rules for addStudent(name)
- If `name` is `null` or blank after trimming, return `"Invalid Name"`
- If the `roster` is full `(getCount() == capacity)`, return `"Roster Full"`
- If a student with the same name already exists, return `"Duplicate Student"`
- Otherwise add the student and return `"Added Brian"`

#### Rules for removeStudent(name)
- If no student with that name exists, return `"Student Not Found"`
- Otherwise remove that student and return `"Removed Brian"`
- **Removal must follow the ArrayList safety rule** **above**

#### Rules for findStudent(name)
- Return the matching `Student` if found
- Otherwise return `null`

#### Rules for applyPayment(payment)
- If `payment.getAmount() <= 0`, return `"Invalid Payment"`
- If the student is not found, return `"Student Not Found"`
- Otherwise:
- - add the payment amount to that student
- - return `"Paid Brian $5.0, total $10.0"`

#### Rules for getTotalPaid()
- Return the sum of paid for all students in the roster 
 
#### Rules for allStudentsPaid(costPerStudent)
- Return `true` only if every student has paid at least `costPerStudent`
- Otherwise return `false`

#### Rules for clear()
- Remove all students from the roster

## Class 5: FrontOffice
### Instance Variables (already declared)
- `nextConfirmationNumber` (int)

### Constructor
```java
public FrontOffice()
```

#### When created:
- `nextConfirmationNumber` starts at `5001`

### Method
```java
public String finalizeTrip(Trip trip, TripRoster roster)
```

#### Rules for finalizeTrip
- If `roster.getCount() == 0`, return `"Empty Roster"`
- If `roster.allStudentsPaid(trip.getCostPerStudent())` is `false`, return `"Unpaid Balance"`
- Otherwise:
- - compute `requiredTotal = trip.getCostPerStudent() * roster.getCount()`
- - compute `collected = roster.getTotalPaid()`
- - return `"Confirmation 5001, Yosemite, students 3, required $30.0, collected $30.0"`
- - clear the roster
- - increment `nextConfirmationNumber` after a successful finalize

### Notes
- Output strings must match exactly (capitalization, spacing, punctuation).
- Do not add, remove, or change method headers.