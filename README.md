# JAVA

# Lab: Java String Handling

Implementation of Lab Exercise 18 focusing on the String, StringBuffer, and StringBuilder classes.

## 🎯 Objectives
* Use **String** for immutable text.
* Use **StringBuffer/StringBuilder** for mutable operations like reversing.
* Use **String in switch cases** (Java 7 feature).
## 📂 Project Structure
```text
.
├── README.md
└── LabManuals/
    ├── Calculator.java
    ├── DemoStringBuilder.java
    └── StringDemo.java
```
## 📂 Programs
* **StringDemo.java**: Reverses input using `StringBuffer.reverse()`.
* **Calculator.java**: Performs math using `switch(String)`.
* **DemoStringBuilder.java**: Demonstrates `append()`, `insert()`, `replace()`, and `delete()`.

---

## 📊 Comparison at a Glance

| Class | Mutability | Performance |
| :--- | :--- | :--- |
| **String** | Immutable | Slower for modifications |
| **StringBuffer** | Mutable | Thread-safe / Synchronized |
| **StringBuilder** | Mutable | Faster / Non-synchronized |
