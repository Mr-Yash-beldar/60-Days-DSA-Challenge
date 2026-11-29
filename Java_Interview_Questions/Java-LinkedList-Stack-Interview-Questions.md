# 📚 Java Collections - LinkedList & Stack Interview Questions with Answers

Try answering each question in your own words. Read the explanation, understand the example, and then practise giving a short interview-style answer.

---

# Part 1: LinkedList Interview Questions

## 1. What is LinkedList in Java?

**Answer:**

`LinkedList` is a class in Java's Collection Framework that stores elements in the form of linked nodes. Each node contains:

- The data (value).
- A reference to the next node.
- A reference to the previous node.

Java's `LinkedList` is a **doubly linked list**. It can grow or shrink dynamically as elements are added or removed.

**Example:**

```java
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        LinkedList<String> names = new LinkedList<>();

        names.add("Rahul");
        names.add("Amit");
        names.add("Priya");

        System.out.println(names);
    }
}
```

**Output:**

```text
[Rahul, Amit, Priya]
```

**Interview point:** A LinkedList stores elements in nodes rather than in one continuous array.

---

## 2. What is a Node?

**Answer:**

A node is an individual unit of a linked list. It stores the actual data and one or more links (references) to other nodes.

In a doubly linked list, each node has three parts:

1. `prev` - reference to the previous node.
2. `data` - the value stored in the node.
3. `next` - reference to the next node.

**Example structure:**

```text
null <- [10] <-> [20] <-> [30] -> null
```

Here:

- The first node stores `10`.
- The second node stores `20`.
- The third node stores `30`.
- Each node is connected to its previous and next node.

**Interview point:** A node stores data and links that connect it to other nodes.

---

## 3. What is the difference between ArrayList and LinkedList?

**Answer:**

Both `ArrayList` and `LinkedList` implement the `List` interface, but they store and manage elements differently.

| Feature | ArrayList | LinkedList |
|---|---|---|
| Internal structure | Resizable array | Doubly linked nodes |
| Access by index | Fast: O(1) | Slow: O(n) |
| Add at the beginning | O(n) | O(1) |
| Add at the end | Amortized O(1) | O(1) |
| Insert in the middle | O(n) | O(n) to reach the position, then O(1) to link |
| Remove from the beginning | O(n) | O(1) |
| Memory usage | Usually lower per element | Higher because nodes store links |
| Best suited for | Frequent reading and index access | Frequent operations at the ends |

**Simple example:**

- `ArrayList`: Like seats in a row with numbered positions. You can quickly reach seat number 5.
- `LinkedList`: Like a treasure hunt where each clue tells you where the next clue is. You follow links to reach the required position.

**Interview answer:** ArrayList uses a resizable array and provides fast index-based access. LinkedList uses doubly linked nodes and provides efficient insertion and removal at its ends.

---

## 4. What is the difference between a singly and doubly linked list?

**Answer:**

A **singly linked list** stores data and a reference to the next node.

A **doubly linked list** stores data and references to both the previous and next nodes.

**Singly linked list:**

```text
[10] -> [20] -> [30] -> null
```

**Doubly linked list:**

```text
null <- [10] <-> [20] <-> [30] -> null
```

| Feature | Singly LinkedList | Doubly LinkedList |
|---|---|---|
| Links per node | One (`next`) | Two (`prev`, `next`) |
| Traversal | Forward only | Forward and backward |
| Memory | Less | More |
| Backward traversal | Not directly possible | Possible |
| Deletion | May need previous node | Easier when the node is already known |

**Interview point:** A doubly linked list supports movement in both directions but requires extra memory for the previous reference.

---

## 5. Why is LinkedList called a dynamic data structure?

**Answer:**

A LinkedList is called dynamic because its size can change during program execution.

- We can add new nodes when required.
- We can remove existing nodes.
- We do not need to declare a fixed capacity in advance.
- It does not need to shift all remaining elements when adding or removing at the beginning.

**Example:**

```java
LinkedList<Integer> numbers = new LinkedList<>();

numbers.add(10);
numbers.add(20);
numbers.add(30);

numbers.removeFirst();
numbers.add(40);

System.out.println(numbers);
```

**Output:**

```text
[20, 30, 40]
```

**Interview point:** A LinkedList grows and shrinks as nodes are added or removed.

---

## 6. Can LinkedList store duplicate elements?

**Answer:**

Yes. Java's `LinkedList` allows duplicate elements because it implements the `List` interface.

**Example:**

```java
LinkedList<Integer> numbers = new LinkedList<>();

numbers.add(10);
numbers.add(20);
numbers.add(10);
numbers.add(30);

System.out.println(numbers);
```

**Output:**

```text
[10, 20, 10, 30]
```

The value `10` appears twice.

---

## 7. Can LinkedList store null values?

**Answer:**

Yes. Java's `LinkedList` allows `null` values.

**Example:**

```java
LinkedList<String> names = new LinkedList<>();

names.add("Rahul");
names.add(null);
names.add("Priya");

System.out.println(names);
```

**Output:**

```text
[Rahul, null, Priya]
```

**Interview point:** LinkedList allows duplicates and multiple null values.

---

## 8. What is the difference between addFirst() and addLast()?

**Answer:**

Both methods add an element to a LinkedList, but they add it at different ends.

- `addFirst()` inserts an element at the beginning.
- `addLast()` inserts an element at the end.

**Example:**

```java
LinkedList<String> names = new LinkedList<>();

names.add("Amit");
names.add("Priya");

names.addFirst("Yash");
names.addLast("Akash");

System.out.println(names);
```

**Output:**

```text
[Yash, Amit, Priya, Akash]
```

**Time complexity:** Both operations take O(1) time in Java's LinkedList.

---

## 9. Is accessing an element by index faster in ArrayList or LinkedList?

**Answer:**

Accessing an element by index is faster in `ArrayList`.

- ArrayList directly calculates the position in its internal array.
- LinkedList starts from one end and follows node references until it reaches the required position.

**Example:**

```java
list.get(4);
```

- ArrayList: O(1)
- LinkedList: O(n)

**Interview point:** Use ArrayList when frequent index-based access is required.

---

## 10. Which data structure does Java's LinkedList internally use?

**Answer:**

Java's `LinkedList` internally uses a **doubly linked list**.

Each node stores:

- A reference to the previous node.
- The element (data).
- A reference to the next node.

Java maintains references to the first and last nodes, which makes operations such as adding or removing at either end efficient.

**Interview point:** Java's `LinkedList` is a doubly linked list and implements both the `List` and `Deque` interfaces.

---

# Part 2: ArrayList vs LinkedList - Understanding the Difference

## 11. Which is faster: ArrayList or LinkedList?

**Answer:**

Neither is always faster. It depends on the operation.

- **Reading by index:** ArrayList is faster because it provides O(1) access.
- **Adding or removing at the beginning:** LinkedList is faster because it can update node links in O(1).
- **Adding at the end:** Both are generally O(1) per operation (ArrayList is amortized O(1)).
- **Searching by value:** Both take O(n) in the general case.

**Real-world example:**

- For a product list where users frequently open an item at a particular index, ArrayList is usually a better choice.
- For a queue where items are frequently added at one end and removed from the other, LinkedList can be useful.

**Important:** LinkedList is not automatically faster for every insertion or deletion. Finding a position by index still takes O(n).

---

## 12. How does insertion and deletion work internally?

**Answer:**

### In ArrayList

ArrayList uses a resizable array.

**Insertion in the middle:**

1. Find the required index.
2. Shift elements to the right to make space.
3. Insert the new element.

**Deletion from the middle:**

1. Find the required index.
2. Remove the element.
3. Shift the remaining elements to the left.

This shifting is why insertion and deletion in the middle generally take O(n) time.

### In LinkedList

LinkedList uses doubly linked nodes.

**Insertion:**

1. Reach the required position.
2. Create a new node.
3. Update the previous node's `next` reference.
4. Update the next node's `prev` reference.
5. Connect the new node.

**Deletion:**

1. Reach the node to remove.
2. Connect its previous node to its next node.
3. Update the neighbouring references.
4. Remove the node from the list.

Once the required node is already known, linking or unlinking it takes O(1). However, finding a node by index takes O(n).

---

## 13. When should we use ArrayList and LinkedList?

**Answer:**

### Use ArrayList when:

- You frequently access elements using indexes.
- You mostly read or iterate over elements.
- You want lower memory overhead per element.
- You usually add elements at the end.

**Example:** Product catalogue, student marks list, employee records displayed by index.

### Use LinkedList when:

- You frequently add or remove elements at the beginning or end.
- You need operations from both ends.
- You want to use it as a `Deque` (double-ended queue).

**Example:** A simple task queue or a sequence where items are frequently added or removed at either end.

**Interview answer:** Choose ArrayList for fast index access and general-purpose list usage. Choose LinkedList when its efficient end operations or deque features are useful.

---

# Part 3: Stack Interview Questions

## 1. What is Stack?

**Answer:**

A Stack is a linear data structure that follows the **LIFO (Last In, First Out)** principle.

This means the element inserted last will be removed first.

The main Stack operations are:

- `push()` - Add an element.
- `pop()` - Remove the top element.
- `peek()` - View the top element without removing it.
- `isEmpty()` - Check whether the Stack is empty.

**Real-world example:**

Think about a stack of plates. You place a new plate on top and normally remove the top plate first.

**Java example:**

```java
import java.util.Stack;

Stack<Integer> stack = new Stack<>();

stack.push(10);
stack.push(20);
stack.push(30);

System.out.println(stack);
```

**Output:**

```text
[10, 20, 30]
```

The top element is `30`.

---

## 2. What is LIFO?

**Answer:**

LIFO stands for **Last In, First Out**.

The element inserted most recently is the first element to be removed.

**Example:**

```text
Push 10
Push 20
Push 30

Top -> 30
       20
       10
```

If we call `pop()`:

- First pop removes `30`.
- Second pop removes `20`.
- Third pop removes `10`.

**Real-world examples:**

- Stack of plates.
- Undo operation in a text editor.
- Browser back-history navigation.

---

## 3. What is the difference between push() and pop()?

**Answer:**

Both are basic Stack operations, but they perform opposite tasks.

- `push()` adds an element to the top of the Stack.
- `pop()` removes and returns the top element.

**Example:**

```java
Stack<Integer> stack = new Stack<>();

stack.push(10);
stack.push(20);
stack.push(30);

System.out.println(stack.pop());
```

**Output:**

```text
30
```

After the `pop()` operation, the Stack contains:

```text
[10, 20]
```

---

## 4. What is the difference between pop() and peek()?

**Answer:**

Both methods access the top element, but their behaviour is different.

- `pop()` returns and removes the top element.
- `peek()` returns the top element without removing it.

**Example:**

```java
Stack<Integer> stack = new Stack<>();

stack.push(10);
stack.push(20);
stack.push(30);

System.out.println(stack.peek());
System.out.println(stack);
```

**Output:**

```text
30
[10, 20, 30]
```

Now:

```java
System.out.println(stack.pop());
System.out.println(stack);
```

**Output:**

```text
30
[10, 20]
```

**Interview point:** Peek only views the top element, whereas pop removes it.

---

## 5. What is Stack Overflow?

**Answer:**

Stack Overflow occurs when we try to insert an element into a Stack that has reached its maximum capacity.

This concept is especially relevant when implementing a Stack using a fixed-size array.

**Example:**

Suppose the Stack capacity is 3.

```text
Push 10
Push 20
Push 30
Push 40
```

The fourth push cannot be performed because the Stack is full.

**In a custom array-based Stack:**

Before inserting, check whether:

```java
top == capacity - 1
```

If true, the Stack is full.

**Interview point:** Stack Overflow means trying to push into a full Stack.

---

## 6. What is Stack Underflow?

**Answer:**

Stack Underflow occurs when we try to remove an element from an empty Stack.

**Example:**

```java
Stack<Integer> stack = new Stack<>();

stack.pop();
```

The Stack is empty, so there is no element to remove. Java's `Stack.pop()` throws an `EmptyStackException`.

**In a custom array-based Stack:**

Before removing, check whether:

```java
top == -1
```

If true, the Stack is empty.

**Interview point:** Stack Underflow means trying to pop from an empty Stack.

---

## 7. What is the time complexity of push() and pop()?

**Answer:**

For a typical Stack implementation:

| Operation | Time Complexity | Explanation |
|---|---|---|
| `push()` | O(1) amortized | Adds an element at the top |
| `pop()` | O(1) | Removes the top element |
| `peek()` | O(1) | Reads the top element |
| `isEmpty()` | O(1) | Checks whether the Stack is empty |
| `search()` | O(n) | May need to search through the elements |

**Important:** In an array-based Stack, a push can occasionally take O(n) when the backing array needs to grow. Therefore, push is O(1) amortized for a dynamically resizing array.

---

## 8. How do you implement Stack using an array?

**Answer:**

We can implement a Stack using an array and a variable called `top`.

Initially:

```java
top = -1;
```

The value `-1` means the Stack is empty.

### Working of operations

**Push:**

1. Check whether the Stack is full.
2. Increase `top` by 1.
3. Store the new element at `array[top]`.

**Pop:**

1. Check whether the Stack is empty.
2. Read the element at `array[top]`.
3. Decrease `top` by 1.
4. Return the removed element.

**Peek:**

1. Check whether the Stack is empty.
2. Return `array[top]` without changing `top`.

**Example:**

```text
Array: [10, 20, 30, _, _]
                 ^
                top
```

Here, `top = 2`, so `30` is the top element.

**Interview point:** An array-based Stack uses an array to store elements and a `top` variable to track the last inserted element.

---

## 9. Can Stack contain duplicate elements?

**Answer:**

Yes. A Stack can contain duplicate elements.

**Example:**

```java
Stack<Integer> stack = new Stack<>();

stack.push(10);
stack.push(20);
stack.push(10);

System.out.println(stack);
```

**Output:**

```text
[10, 20, 10]
```

The value `10` can be inserted more than once.

---

## 10. What is the difference between Stack and Queue?

**Answer:**

Stack and Queue are both linear data structures, but they follow different rules for inserting and removing elements.

| Feature | Stack | Queue |
|---|---|---|
| Principle | LIFO | FIFO |
| Full form | Last In, First Out | First In, First Out |
| Insertion | `push()` | `offer()` / `add()` |
| Removal | `pop()` | `poll()` / `remove()` |
| Main access point | Top | Front |
| Example | Stack of plates | People waiting in a line |

**Stack example:**

```text
Push: 10, 20, 30

Pop order:
30 -> 20 -> 10
```

**Queue example:**

```text
Insert: 10, 20, 30

Remove order:
10 -> 20 -> 30
```

**Real-world examples:**

- Stack: Undo operation.
- Queue: Printer job scheduling.

**Interview point:** Stack follows LIFO, while Queue follows FIFO.

---

# Part 4: Important Java Interview Notes

## 1. Is Java's Stack class available in the Collection Framework?

Yes. Java provides the `java.util.Stack` class.

```java
import java.util.Stack;
```

It is a legacy class that extends `Vector`.

## 2. What is the modern alternative to Java Stack?

`ArrayDeque` is generally recommended for Stack operations in modern Java when thread safety is not required.

**Example:**

```java
import java.util.ArrayDeque;
import java.util.Deque;

Deque<Integer> stack = new ArrayDeque<>();

stack.push(10);
stack.push(20);
stack.push(30);

System.out.println(stack.pop());
```

**Output:**

```text
30
```

## 3. Can ArrayDeque store null?

No. `ArrayDeque` does not permit null elements.

---

# ✅ Interview Preparation Completed!

**Topics Covered:**

- LinkedList fundamentals
- Node structure
- Singly vs Doubly LinkedList
- ArrayList vs LinkedList
- Internal insertion and deletion
- Time complexity
- Real-world use cases
- Stack fundamentals
- LIFO principle
- Push, Pop and Peek
- Stack Overflow and Underflow
- Stack implementation using an array
- Stack vs Queue
- Java Stack and ArrayDeque
