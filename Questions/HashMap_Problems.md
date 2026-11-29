# 📚 Java HashMap - Array & String Assignments

Today's focus: **Solving common array and string problems using HashMap.**

Try these programs yourself.

---

## 🔹 Question 1: Character Frequency

**Description:**

Given a string, count how many times each character appears.

- Store each character as the key.
- Store its frequency as the value.
- Print each character with its count.

**Sample Input:**

```text
programming
```

**Sample Output:**

```text
p: 1
r: 2
o: 1
g: 2
a: 1
m: 2
i: 1
n: 1
```

---

## 🔹 Question 2: First Non-Repeating Character

**Description:**

Given a string, find the first character that appears only once.

- Store character frequencies in a HashMap.
- Traverse the string again.
- Find the first character whose frequency is 1.
- If no such character exists, print `No non-repeating character`.

**Sample Input:**

```text
swiss
```

**Sample Output:**

```text
w
```

---

## 🔹 Question 3: Two Sum

**Description:**

Given an array and a target value, find two numbers whose sum equals the target.

- Use a HashMap to store previously visited numbers.
- Calculate `target - currentNumber`.
- Check whether the required number already exists in the map.
- Print the pair if found.

**Sample Input:**

```text
5
2 7 11 15 3
10
```

**Sample Output:**

```text
7 3
```

---

## 🔹 Question 4: Remove Duplicates from an Array

**Description:**

Given an array, remove duplicate elements and print only unique elements.

- Use a HashMap to track elements already visited.
- Preserve the original order of first occurrences.

**Sample Input:**

```text
8
4 3 2 4 2 7 3 1
```

**Sample Output:**

```text
4 3 2 7 1
```

---

## 🔹 Question 5: Count Distinct Elements

**Description:**

Given an array, count the total number of distinct elements.

- Insert array elements into a HashMap.
- Print the number of unique keys.

**Sample Input:**

```text
7
1 2 2 3 4 4 5
```

**Sample Output:**

```text
5
```

---

## 🔹 Question 6: Array Subset Check

**Description:**

Given two arrays, check whether the second array is a subset of the first array.

- Store the frequencies of elements from the first array in a HashMap.
- Check whether every element of the second array is available.
- Handle duplicate elements correctly.
- Print `Yes` or `No`.

**Sample Input:**

```text
6
1 2 2 3 4 5
3
2 3 5
```

**Sample Output:**

```text
Yes
```

**Another Sample Input:**

```text
5
1 2 2 3 4
3
2 2 2
```

**Another Sample Output:**

```text
No
```

---

## 🔹 Question 7: Array Intersection

**Description:**

Given two arrays, find the common elements present in both arrays.

- Store elements of the first array in a HashMap.
- Traverse the second array.
- Collect matching elements.
- Print each common value only once.
- Preserve the order of first appearance in the second array.

**Sample Input:**

```text
6
1 2 2 3 4 5
5
2 3 3 5 6
```

**Sample Output:**

```text
2 3 5
```

---

## 🔹 Question 8: First Repeating Element

**Description:**

Given an array, find the first element that appears more than once.

- Use a HashMap to track element frequencies.
- Find the repeating element whose first occurrence is earliest in the array.
- If no element repeats, print `No repeating element`.

**Sample Input:**

```text
7
10 5 3 4 3 5 6
```

**Sample Output:**

```text
5
```

---

## 🔹 Question 9: Majority Element

**Description:**

Given an array of size `n`, find the majority element.

A majority element is an element that appears more than `n/2` times.

- Count the frequency of every element using a HashMap.
- Find the element whose frequency is greater than `n/2`.
- If no majority element exists, print `No majority element`.

**Sample Input:**

```text
7
2 2 1 1 2 2 2
```

**Sample Output:**

```text
2
```

---

## 🔹 Question 10: Word Frequency in a Sentence

**Description:**

Given a sentence, count how many times each word appears.

- Split the sentence into words.
- Store each word as the key.
- Store its frequency as the value.
- Treat uppercase and lowercase words as the same.
- Print words in the order of their first appearance.

**Sample Input:**

```text
java is easy and java is powerful
```

**Sample Output:**

```text
java: 2
is: 2
easy: 1
and: 1
powerful: 1
```

---

## ✅ Topics Covered

- HashMap fundamentals
- Key-value pairs
- Character frequency
- First non-repeating character
- Two Sum problem
- Removing duplicates
- Counting distinct elements
- Array subset check
- Array intersection
- First repeating element
- Majority element
- Word frequency

**Practice Tip:** First solve each problem using loops and HashMap. Then try explaining the approach and time complexity of each solution in your own words.

---

✅ **HashMap Assignments Completed!**
