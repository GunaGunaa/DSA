# 📚 DSA Fundamentals & Big O Notation

## 🎯 What is DSA?

**DSA** stands for **Data Structures and Algorithms**:
- **Data Structures**: Ways to organize and store data efficiently (Arrays, Lists, Trees, Graphs, etc.)
- **Algorithms**: Step-by-step procedures to solve problems (Sorting, Searching, Dynamic Programming, etc.)

**Why Learn DSA?**
- Essential for technical interviews
- Improves problem-solving skills
- Optimizes code performance
- Foundation for advanced programming

---

## ⏱️ Big O Notation

### What is Big O?

**Big O notation** describes how the runtime or space requirements of an algorithm grow as input size increases.

**Key Points:**
- Describes **worst-case** scenario
- Focuses on **growth rate**, not exact time
- Drops constants and lower-order terms
- Example: O(2n) → O(n), O(n² + n) → O(n²)

### Common Time Complexities

| Notation | Name | Example | Description |
|----------|------|---------|-------------|
| **O(1)** | Constant | Array access | Time doesn't change with input size |
| **O(log n)** | Logarithmic | Binary search | Time grows slowly (doubling input adds one step) |
| **O(n)** | Linear | Linear search | Time grows proportionally with input |
| **O(n log n)** | Linearithmic | Merge sort, Quick sort | Common for efficient sorting |
| **O(n²)** | Quadratic | Nested loops | Time grows with square of input |
| **O(n³)** | Cubic | Triple nested loops | Time grows with cube of input |
| **O(2ⁿ)** | Exponential | Recursive Fibonacci | Time doubles with each input increase |
| **O(n!)** | Factorial | Permutations | Extremely slow, avoid if possible |

### Visual Comparison

```
O(1)        < O(log n) < O(n) < O(n log n) < O(n²) < O(n³) < O(2ⁿ) < O(n!)
Fastest                                                                 Slowest
```

### Examples

```java
// O(1) - Constant Time
int getFirst(int[] arr) {
    return arr[0];  // Always one operation
}

// O(log n) - Logarithmic Time
int binarySearch(int[] arr, int target) {
    int left = 0, right = arr.length - 1;
    while (left <= right) {
        int mid = left + (right - left) / 2;
        if (arr[mid] == target) return mid;
        if (arr[mid] < target) left = mid + 1;
        else right = mid - 1;
    }
    return -1;
}

// O(n) - Linear Time
int findMax(int[] arr) {
    int max = arr[0];
    for (int num : arr) {  // One loop
        if (num > max) max = num;
    }
    return max;
}

// O(n log n) - Linearithmic Time
void mergeSort(int[] arr) {
    // Divide and conquer: O(log n) levels × O(n) work per level
    Arrays.sort(arr);  // Most efficient sorting
}

// O(n²) - Quadratic Time
void printPairs(int[] arr) {
    for (int i = 0; i < arr.length; i++) {      // n iterations
        for (int j = i + 1; j < arr.length; j++) {  // n iterations
            System.out.println(arr[i] + ", " + arr[j]);
        }
    }
    // Total: n × n = n²
}

// O(2ⁿ) - Exponential Time
int fibonacci(int n) {
    if (n <= 1) return n;
    return fibonacci(n - 1) + fibonacci(n - 2);  // Two recursive calls
}
```

---

## 📊 Space Complexity

**Space Complexity** measures how much memory an algorithm uses relative to input size.

### Common Space Complexities

| Notation | Description | Example |
|----------|-------------|---------|
| **O(1)** | Constant space | Variables, no extra data structures |
| **O(n)** | Linear space | Arrays, lists proportional to input |
| **O(n²)** | Quadratic space | 2D matrices, nested structures |
| **O(log n)** | Logarithmic space | Recursion depth in balanced trees |

### Examples

```java
// O(1) Space - Constant
int sum(int[] arr) {
    int total = 0;  // Only one variable
    for (int num : arr) {
        total += num;
    }
    return total;
}

// O(n) Space - Linear
int[] copyArray(int[] arr) {
    int[] copy = new int[arr.length];  // New array of size n
    for (int i = 0; i < arr.length; i++) {
        copy[i] = arr[i];
    }
    return copy;
}

// O(n) Space - Recursion Stack
int factorial(int n) {
    if (n <= 1) return 1;
    return n * factorial(n - 1);  // n recursive calls = O(n) stack space
}
```

---

## 🏗️ Common Data Structures

### Linear Structures

| Structure | Access | Search | Insert | Delete | Use Case |
|-----------|--------|--------|--------|--------|----------|
| **Array** | O(1) | O(n) | O(n) | O(n) | Fixed size, random access |
| **ArrayList** | O(1) | O(n) | O(1) amortized | O(n) | Dynamic size, random access |
| **LinkedList** | O(n) | O(n) | O(1) | O(1) | Frequent insertions/deletions |
| **Stack** | O(1) top | O(n) | O(1) | O(1) | LIFO operations |
| **Queue** | O(1) front | O(n) | O(1) | O(1) | FIFO operations |

### Non-Linear Structures

| Structure | Search | Insert | Delete | Use Case |
|-----------|--------|--------|--------|----------|
| **HashSet** | O(1) avg | O(1) avg | O(1) avg | Unique elements, fast lookup |
| **HashMap** | O(1) avg | O(1) avg | O(1) avg | Key-value pairs |
| **TreeSet** | O(log n) | O(log n) | O(log n) | Sorted unique elements |
| **Binary Search Tree** | O(log n) | O(log n) | O(log n) | Sorted data, efficient search |
| **Heap** | O(1) min/max | O(log n) | O(log n) | Priority queue, min/max access |

---

## 🔄 Common Algorithms

### Sorting Algorithms

| Algorithm | Best | Average | Worst | Space | Stable |
|-----------|------|---------|-------|-------|--------|
| **Bubble Sort** | O(n) | O(n²) | O(n²) | O(1) | Yes |
| **Selection Sort** | O(n²) | O(n²) | O(n²) | O(1) | No |
| **Insertion Sort** | O(n) | O(n²) | O(n²) | O(1) | Yes |
| **Merge Sort** | O(n log n) | O(n log n) | O(n log n) | O(n) | Yes |
| **Quick Sort** | O(n log n) | O(n log n) | O(n²) | O(log n) | No |
| **Heap Sort** | O(n log n) | O(n log n) | O(n log n) | O(1) | No |

### Searching Algorithms

| Algorithm | Time | Space | Requirement |
|-----------|------|-------|-------------|
| **Linear Search** | O(n) | O(1) | None |
| **Binary Search** | O(log n) | O(1) | Sorted array |
| **Hash Table Search** | O(1) avg | O(n) | Hash function |

---

## 🎯 Problem-Solving Approach

### 1. Understand the Problem
- Read carefully, identify constraints
- Ask clarifying questions
- Identify input/output format

### 2. Think of Examples
- Start with simple cases
- Consider edge cases (empty, single element, duplicates)
- Think of large inputs

### 3. Break Down the Problem
- Identify subproblems
- Think of similar problems you've seen
- Consider different approaches

### 4. Choose an Approach
- **Brute Force**: Start simple, then optimize
- **Optimize**: Use better data structures/algorithms
- **Trade-offs**: Time vs Space complexity

### 5. Code the Solution
- Write clean, readable code
- Use meaningful variable names
- Add comments for complex logic

### 6. Test & Debug
- Test with examples
- Check edge cases
- Verify time/space complexity

### 7. Optimize
- Can you improve time complexity?
- Can you reduce space complexity?
- Is there a better approach?

---

## 💡 Best Practices

### Code Quality
- Write readable, maintainable code
- Use meaningful variable names
- Add comments for complex logic
- Follow consistent coding style

### Performance
- Choose appropriate data structures
- Avoid premature optimization
- Consider time vs space trade-offs
- Profile before optimizing

### Problem Solving
- Practice regularly
- Solve problems step by step
- Learn from solutions
- Focus on understanding, not memorizing

### Interview Tips
- Think out loud
- Start with brute force, then optimize
- Ask clarifying questions
- Test your solution
- Discuss time/space complexity

---

## 📈 Complexity Analysis Tips

### How to Calculate Big O

1. **Count Operations**: Count the number of basic operations
2. **Find Dominant Term**: Identify the term that grows fastest
3. **Drop Constants**: O(2n) → O(n), O(5) → O(1)
4. **Drop Lower Terms**: O(n² + n) → O(n²)

### Common Patterns

```java
// Single Loop → O(n)
for (int i = 0; i < n; i++) { }

// Nested Loops → O(n²)
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) { }
}

// Divide in Half → O(log n)
while (n > 0) {
    n = n / 2;
}

// Recursion with 2 calls → O(2ⁿ)
function(n) {
    return function(n-1) + function(n-2);
}

// Recursion with 1 call → O(n)
function(n) {
    return function(n-1);
}
```

---

## 🔍 Quick Reference

### Time Complexity Cheat Sheet

| Operation | Array | ArrayList | LinkedList | HashSet | HashMap |
|-----------|-------|-----------|------------|---------|---------|
| **Access** | O(1) | O(1) | O(n) | N/A | O(1) |
| **Search** | O(n) | O(n) | O(n) | O(1) | O(1) |
| **Insert** | O(n) | O(1) | O(1) | O(1) | O(1) |
| **Delete** | O(n) | O(n) | O(1) | O(1) | O(1) |

### When to Use What

- **Array/ArrayList**: Random access, fixed/dynamic size
- **LinkedList**: Frequent insertions/deletions, no random access needed
- **HashSet/HashMap**: Fast lookups, no ordering needed
- **TreeSet/TreeMap**: Sorted data, range queries
- **Stack**: LIFO operations (undo, backtracking)
- **Queue**: FIFO operations (BFS, scheduling)

---

## 📚 Resources

- [Big O Cheat Sheet](https://www.bigocheatsheet.com/)
- [GeeksforGeeks - Time Complexity](https://www.geeksforgeeks.org/time-complexity-and-space-complexity/)
- [LeetCode - Complexity Analysis](https://leetcode.com/explore/learn/card/the-leetcode-style-guide/)
- [Visualgo - Algorithm Visualizations](https://visualgo.net/)

---

## 🎓 Summary

**Key Takeaways:**
- Big O describes how algorithms scale with input size
- Focus on worst-case scenario and growth rate
- Choose data structures based on operations needed
- Practice analyzing time/space complexity
- Start simple, then optimize

**Remember**: Understanding complexity helps you write efficient code and solve problems better!

