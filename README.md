# 24012011180_MAD_CLASS_PRACTICAL1
# 📱 Practical-1 — Kotlin Programs

> **Aim:** Develop Kotlin programs demonstrating various programming concepts.

---

## 🎯 Objective

This practical demonstrates **Object-Oriented Programming in Kotlin**, with a focus on:

* Classes and Objects
* Primary Constructors
* Secondary Constructors
* Inheritance
* Parent and Child Classes
* `ArrayList`
* Displaying object information

---

# 🧩 Program 1 — Product & Laptop

## 📌 Problem Statement

Create two classes named **Product** and **Laptop**.

* `Product` acts as the **parent class**.
* `Laptop` acts as the **child class**.
* Product contains:

  * Product Name
  * Quantity
  * Amount per Quantity
* Laptop contains:

  * CPU Name
  * RAM Size
  * HDD Size
  * Other laptop configuration details
* Create both **primary and secondary constructors**.
* Create an `ArrayList` containing **5 Laptop objects**.
* Display information of all laptop objects.

## 🏗️ Class Relationship

```text
              Product
                 │
              inherits
                 ↓
              Laptop
```

### Product

```text
Product
├── name
├── quantity
└── amount
```

### Laptop

```text
Laptop
├── CPU Name
├── RAM Size
├── HDD Size
└── Inherited Product properties
```

## 🔑 Important Concepts

### Primary Constructor

The primary constructor is declared directly with the class.

```kotlin
open class Product(
    var name: String,
    var quantity: Int,
    var amount: Double
)
```

### Secondary Constructor

A class can also have one or more secondary constructors.

```kotlin
constructor(name: String, quantity: Int)
    : this(name, quantity, 0.0)
```

> **Note:** A secondary constructor must have a different parameter signature from the primary constructor.

### Inheritance

The `Laptop` class inherits from `Product`:

```kotlin
class Laptop(
    name: String,
    quantity: Int,
    amount: Double,
    var cpuName: String,
    var ramSize: String,
    var hddSize: String
) : Product(name, quantity, amount)
```

Here, `Product` is the **parent/superclass**, while `Laptop` is the **child/subclass**.

## 📋 ArrayList

Five laptop objects are stored in an `ArrayList`:

```kotlin
val laptops = ArrayList<Laptop>()
```

Objects are added using:

```kotlin
laptops.add(...)
```

The objects can then be displayed using a loop.

---

# 👤 Program 2 — Person & Student

## 📌 Problem Statement

Create two classes named **Person** and **Student**.

* `Person` acts as the **parent class**.
* `Student` acts as the **child class**.
* Person contains:

  * First Name
  * Last Name
  * Age
* Student contains:

  * Enrollment Number
  * Branch
  * Class
  * Lab Batch
  * Other student details
* Create both **primary and secondary constructors**.
* Create an `ArrayList` containing **5 Student objects**.
* Display information of all student objects.

## 🏗️ Class Relationship

```text
               Person
                  │
               inherits
                  ↓
               Student
```

### Person

```text
Person
├── First Name
├── Last Name
└── Age
```

### Student

```text
Student
├── Enrollment No.
├── Branch
├── Class
├── Lab Batch
└── Inherited Person properties
```

---

# 📚 Key Kotlin Concepts

| Concept                   | Description                                                    |
| ------------------------- | -------------------------------------------------------------- |
| **Class**                 | Blueprint used to create objects                               |
| **Object**                | Instance of a class                                            |
| **Primary Constructor**   | Constructor declared in the class header                       |
| **Secondary Constructor** | Additional constructor declared inside the class               |
| **Inheritance**           | Allows a child class to reuse properties/functions of a parent |
| `open`                    | Allows a Kotlin class to be inherited                          |
| `ArrayList`               | Collection used to store multiple objects                      |
| `: Parent(...)`           | Used to inherit from and call the parent constructor           |
| `this(...)`               | Used for constructor delegation within the same class          |
| `super`                   | Used to access members of the parent class                     |

---

# ⚠️ Constructor Restriction

A class **can have both a primary and secondary constructor**.

For example:

```kotlin
class Product(
    var name: String,
    var quantity: Int,
    var amount: Double
) {

    constructor(name: String, quantity: Int)
        : this(name, quantity, 0.0)
}
```

However, the secondary constructor **cannot have the same parameter signature** as the primary constructor.

❌ Invalid:

```text
Primary:   Product(String, Int, Double)
Secondary: Product(String, Int, Double)
```

✅ Valid:

```text
Primary:   Product(String, Int, Double)
Secondary: Product(String, Int)
```

A parent class can also have **multiple secondary constructors**, provided their parameter signatures are different.

---

# 📁 Updated / Added Files

> Add the exact files modified or created during development.

*
*
*
*

---

# ▶️ How to Run

1. Open the Kotlin project in **IntelliJ IDEA**.
2. Open the `.kt` source file.
3. Make sure the `main()` function is present.
4. Run the program.
5. Verify the details of all **5 laptops and 5 students** in the output console.

---

# ✅ Result

Successfully implemented Kotlin programs demonstrating **classes, objects, primary and secondary constructors, inheritance, ArrayList, and object information display**.
