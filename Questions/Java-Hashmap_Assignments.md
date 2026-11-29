# 📚 Java HashMap - Assignments

Today's focus: **HashMap operations and real-world implementation.**

Try these programs yourself. Don't just copy the code!

---

## 🔹 Assignment 1: Basic HashMap

**Easy**

Create a HashMap containing 5 students.

- Student ID as Key.
- Student name as Value.
- Print all student records.
- Print the total number of students.

**Expected Output:**

```text
Student Records:
101 = Rahul
102 = Amit
103 = Priya
104 = Sneha
105 = Yash

Total Students: 5
```

---

## 🔹 Assignment 2: Product Management

**Description:**

Create the following HashMap:

```java
HashMap<Integer, String> products;
```

Add the following products:

```text
101 → Laptop
102 → Mobile
103 → Keyboard
104 → Mouse
```

Now perform these operations:

- Find product with ID 102.
- Update product 103 to `"Mechanical Keyboard"`.
- Remove product 104.
- Print all remaining products.

**Expected Output:**

```text
Product with ID 102: Mobile

Updated Products:
101 = Laptop
102 = Mobile
103 = Mechanical Keyboard
```

---

## 🔹 Assignment 3: Count Character Frequency

**Description:**

Given a string, count how many times each character appears.

- Use `HashMap<Character, Integer>`.
- Character as Key.
- Frequency as Value.

**Sample Input:**

```text
banana
```

**Expected Output:**

```text
b = 1
a = 3
n = 2
```

**Hint:** Use `getOrDefault()` to simplify frequency counting.

---

## 🔹 Assignment 4: Count Word Frequency

**Description:**

Given a sentence, count how many times each word appears.

- Use `HashMap<String, Integer>`.
- Word as Key.
- Frequency as Value.
- Print each word with its count.

**Sample Input:**

```text
java is easy java is powerful
```

**Expected Output:**

```text
java = 2
is = 2
easy = 1
powerful = 1
```

**Hint:** Use `split(" ")` to separate words and `getOrDefault()` to count frequencies.

---

## 🔹 Assignment 5: Real-World Scenario - Employee Management System

**Description:**

Build a simple Employee Management System using HashMap.

Store:

```java
Employee ID → Employee Salary
```

Use:

```java
HashMap<Integer, Double> employees;
```

Implement the following operations:

1. **Add Employee**
   - Add employee ID and salary.

2. **Search Employee Salary**
   - Enter employee ID.
   - Display the employee's salary.

3. **Update Salary**
   - Enter employee ID.
   - Update the employee's salary.

4. **Remove Employee**
   - Remove employee using employee ID.

5. **Display All Employees**
   - Print all employee IDs and salaries.

**Sample Operations:**

```text
Add Employee:
101 → 25000
102 → 35000
103 → 45000

Search Employee:
Enter ID: 102
Salary: 35000

Update Salary:
Enter ID: 102
New Salary: 40000

Remove Employee:
Enter ID: 103

Display All Employees:
101 = 25000.0
102 = 40000.0
```

---

## ✅ Topics Covered

- Creating a HashMap
- Key-value pairs
- `put()` method
- `get()` method
- `getOrDefault()` method
- `putIfAbsent()` method
- `replace()` method
- `remove()` method
- `containsKey()` method
- `size()` method
- `keySet()` and `entrySet()`
- Character frequency
- Word frequency
- Real-world Employee Management System

---

✅ **HashMap Assignments Completed!**
