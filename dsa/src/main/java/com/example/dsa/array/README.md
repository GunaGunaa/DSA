# 📚 Array Problems - Easy Level

## 📋 Problems List

| #  | Problem                             | Link                                                                                                                 |
| -- | ----------------------------------- | -------------------------------------------------------------------------------------------------------------------- |
| 1  | Two Sum                             | [LeetCode – Two Sum](https://leetcode.com/problems/two-sum/)                                                         |
| 2  | Remove Duplicates from Sorted Array | [LeetCode – Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) |
| 3  | Running Sum of 1d Array             | [LeetCode – Running Sum of 1d Array](https://leetcode.com/problems/running-sum-of-1d-array/)                         |
| 4  | Sort Array By Parity                | [LeetCode – Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/)                               |
| 5  | Shuffle the Array                   | [LeetCode – Shuffle the Array](https://leetcode.com/problems/shuffle-the-array/)                                     |
| 6  | Apply Operations to an Array        | [LeetCode – Apply Operations to an Array](https://leetcode.com/problems/apply-operations-to-an-array/)               |
| 7  | Intersection of Two Arrays          | [LeetCode – Intersection of Two Arrays](https://leetcode.com/problems/intersection-of-two-arrays/)                   |
| 8  | Two Sum II – Input Array Is Sorted  | [LeetCode – Two Sum II – Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)     |
| 9  | String Matching in an Array         | [LeetCode – String Matching in an Array](https://leetcode.com/problems/string-matching-in-an-array/)                 |
| 10 | Merge Sorted Array                  | [LeetCode – Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/)                                   |

✅ 1. Majority Element

Pattern: HashMap / Counting
Link: https://leetcode.com/problems/majority-element/

✅ 2. Move Zeroes

Pattern: Two Pointers
Link: https://leetcode.com/problems/move-zeroes/

✅ 3. Reverse String

Pattern: Two Pointers (left–right swap)
Link: https://leetcode.com/problems/reverse-string/

✅ 4. Best Time to Buy and Sell Stock

Pattern: Sliding Window / Min-tracking
Link: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/

✅ 5. Find Pivot Index

Pattern: Prefix Sum
Link: https://leetcode.com/problems/find-pivot-index/
---

#	Problem	Pattern	Link
1	Find the Highest Altitude	Prefix Sum	https://leetcode.com/problems/find-the-highest-altitude/

2	Remove Element	Two Pointers	https://leetcode.com/problems/remove-element/

3	Relative Sort Array	Sorting + Hashing	https://leetcode.com/problems/relative-sort-array/

4	Contains Duplicate	Set Lookup	https://leetcode.com/problems/contains-duplicate/

5	Squares of a Sorted Array	Two Pointers (Left/Right)	https://leetcode.com/problems/squares-of-a-sorted-array/

## 🔧 Java Collections - Key Methods

| Structure       | Key Methods                           |
| --------------- | ------------------------------------- |
| **List**        | add, get, set, remove, size, contains |
| **Set**         | add, remove, contains, retainAll      |
| **Map**         | put, get, remove, containsKey, keySet |
| **Queue**       | add, offer, poll, peek                |
| **Deque**       | addFirst, addLast, peekFirst          |
| **Stack**       | push, pop, peek                       |
| **Collections** | sort, reverse, max, min               |

---

## 📖 Array Fundamentals

> **Note**: Code examples assume these imports:
> ```java
> import java.util.*;
> import java.util.stream.Collectors;
> import java.util.Arrays;
> ```

### Declaration & Initialization
```java
int[] arr1 = new int[5];              // Size 5, all zeros
int[] arr2 = {1, 2, 3, 4, 5};        // Initialize with values
int[][] matrix = new int[3][4];      // 2D array: 3 rows, 4 columns
int[][] jagged = new int[3][];       // Jagged array
```

### Traversal
```java
// Traditional for loop
for (int i = 0; i < arr.length; i++) { }

// Enhanced for loop
for (int num : arr) { }

// Reverse traversal
for (int i = arr.length - 1; i >= 0; i--) { }

// Two pointers
int left = 0, right = arr.length - 1;
while (left < right) { left++; right--; }
```

### Common Operations
```java
// Access & Modify
int value = arr[0];
arr[0] = 10;

// Sort
Arrays.sort(arr);                      // Ascending (int[])
Integer[] arrObj = {5, 2, 8, 1, 9};
Arrays.sort(arrObj, Collections.reverseOrder()); // Descending

// Search
Arrays.binarySearch(arr, key);        // Must be sorted
// For contains check with primitive array:
boolean found = Arrays.stream(arr).anyMatch(x -> x == value);

// Copy
int[] copy = Arrays.copyOf(arr, arr.length);
int[] copy2 = arr.clone();

// Convert
List<Integer> list = Arrays.stream(arr).boxed().collect(Collectors.toList());
int[] arrFromList = list.stream().mapToInt(i -> i).toArray();

// Print
System.out.println(Arrays.toString(arr));
System.out.println(Arrays.deepToString(matrix));
```

### 2D Array Operations
```java
int[][] matrix = new int[3][4];
int rows = matrix.length;
int cols = matrix[0].length;

// Traverse
for (int i = 0; i < matrix.length; i++) {
    for (int j = 0; j < matrix[i].length; j++) {
        // Process matrix[i][j]
    }
}
```

---

## 🎯 Common Patterns & Techniques

### 1. Two Pointers
**Use**: Sorted arrays, removing duplicates, palindrome checks
```java
int left = 0, right = arr.length - 1;
while (left < right) {
    // Process arr[left] and arr[right]
    left++; right--;
}
```

### 2. Sliding Window
**Use**: Subarray problems, max/min in window
```java
int left = 0;
for (int right = 0; right < arr.length; right++) {
    // Expand window
    while (/* condition */) {
        // Shrink window
        left++;
    }
}
```

### 3. Prefix Sum
**Use**: Range sum queries, cumulative operations
```java
int[] prefix = new int[arr.length];
prefix[0] = arr[0];
for (int i = 1; i < arr.length; i++) {
    prefix[i] = prefix[i-1] + arr[i];
}
// Sum from i to j: prefix[j] - prefix[i-1]
```

### 4. Hash Map Lookups
**Use**: Finding pairs, frequency counting
```java
Map<Integer, Integer> map = new HashMap<>();
for (int i = 0; i < arr.length; i++) {
    if (map.containsKey(target - arr[i])) {
        // Found pair
    }
    map.put(arr[i], i);
}
```

### 5. In-Place Modification
**Use**: Space optimization
```java
int writePos = 0;
for (int i = 0; i < arr.length; i++) {
    if (/* condition */) {
        arr[writePos++] = arr[i];
    }
}
```

---

## ⏱️ Time & Space Complexity

| Operation | Time | Space | Notes |
|-----------|------|-------|-------|
| Access by Index | O(1) | O(1) | Direct access |
| Linear Search | O(n) | O(1) | Traverse array |
| Binary Search | O(log n) | O(1) | Must be sorted |
| Sort | O(n log n) | O(1) | In-place |
| Copy | O(n) | O(n) | New array |
| Two Pointers | O(n) | O(1) | Single pass |
| Sliding Window | O(n) | O(1) | Single pass |
| Prefix Sum | O(n) | O(n) | Precomputation |

---

## 📊 Problem Categories

1. **Two Sum / Pair Problems** - Hash Map or Two Pointers
2. **Subarray Problems** - Sliding Window, Prefix Sum, Kadane's
3. **Sorting & Searching** - Binary Search variations
4. **Two Pointers** - Remove duplicates, move zeros
5. **Prefix Sum** - Range queries, running sum
6. **Frequency Counting** - Hash Map for frequency
7. **In-Place Operations** - Rotate, reverse array
8. **Matrix Problems** - Spiral traversal, rotation

---

## 💡 Tips & Common Pitfalls

### Edge Cases
```java
// Always check bounds
if (i >= 0 && i < arr.length) { }

// Handle empty/null
if (arr == null || arr.length == 0) return;

// Single element
if (arr.length == 1) return arr[0];
```

### Important Notes
- Arrays: `arr.length` (property, not method)
- Strings: `str.length()` (method)
- Arrays passed by reference (modifications affect original)
- Use `Arrays.copyOf()` for copies
- Check for integer overflow when summing

### Performance Tips
- Use `HashSet` for existence checks (O(1))
- Two Pointers reduces O(n²) to O(n)
- Early exit with `break` or `return`
- Work in-place when possible
- Binary search when sorted (O(log n) vs O(n))

---

## 🧮 Common Algorithms

### Reverse Array
```java
public void reverse(int[] arr) {
    int left = 0, right = arr.length - 1;
    while (left < right) {
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++; right--;
    }
}
```

### Maximum Subarray (Kadane's)
```java
public int maxSubarraySum(int[] arr) {
    int maxSoFar = arr[0];
    int maxEndingHere = arr[0];
    for (int i = 1; i < arr.length; i++) {
        maxEndingHere = Math.max(arr[i], maxEndingHere + arr[i]);
        maxSoFar = Math.max(maxSoFar, maxEndingHere);
    }
    return maxSoFar;
}
```

### Move Zeros to End
```java
public void moveZeros(int[] arr) {
    int writePos = 0;
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] != 0) {
            arr[writePos++] = arr[i];
        }
    }
    while (writePos < arr.length) {
        arr[writePos++] = 0;
    }
}
```

### Find Duplicates
```java
public List<Integer> findDuplicates(int[] arr) {
    Set<Integer> seen = new HashSet<>();
    Set<Integer> duplicates = new HashSet<>();
    for (int num : arr) {
        if (!seen.add(num)) {
            duplicates.add(num);
        }
    }
    return new ArrayList<>(duplicates);
}
```

---

## 📝 Quick Cheat Sheet

```java
// Initialize
int[] arr = new int[n];
int[] arr = {1, 2, 3};

// Access
arr[i]                    // Get
arr[i] = value            // Set
arr.length                // Length

// Sort & Search
Arrays.sort(arr);
Arrays.binarySearch(arr, key);

// Copy & Convert
int[] copy = Arrays.copyOf(arr, arr.length);
List<Integer> list = Arrays.stream(arr).boxed().collect(Collectors.toList());

// Print
System.out.println(Arrays.toString(arr));
```

**Most Used Patterns:**
- Two Pointers: `left = 0, right = arr.length - 1`
- Sliding Window: `for (right = 0; right < n; right++)`
- Prefix Sum: `prefix[i] = prefix[i-1] + arr[i]`
- Hash Map: `Map<Integer, Integer> map = new HashMap<>()`

---

## 📚 Resources

- [Java Arrays Documentation](https://docs.oracle.com/javase/8/docs/api/java/util/Arrays.html)
- [LeetCode Array Tag](https://leetcode.com/tag/array/)
- [GeeksforGeeks - Arrays](https://www.geeksforgeeks.org/array-data-structure/)
