# 📘 DSA Learning Plan for Java Developers

### 👋 About This Repository
This repository is my personal **DSA (Data Structures & Algorithms)** learning space using **Java** inside Android Studio.  
I practice, track progress, and revise all DSA concepts here — topic by topic — to prepare for top tech interviews.

---

## 🗓️ Study Plan Overview

| Day | Focus Area | Goal |
|-----|-------------|------|
| Mon–Fri | Learn + Practice (2 hrs/day) | Study one DSA topic, solve 2–3 problems |
| Sat–Sun | Revise + Deep Practice | Revise week’s topics, 5–6 problems/day |

---

## 🧩 Core Topics Checklist

### 1️⃣ **Basics**
- [ ] Java syntax refresh (loops, arrays, classes, etc.)
- [ ] Time & Space Complexity  
- [ ] Recursion fundamentals  
- [ ] How to approach coding problems (pattern recognition)

📂 Folder: `src/main/java/com/example/dsa/basics/`

---

### 2️⃣ **Arrays**
- [ ] Traversal, Insertion, Deletion
- [ ] Prefix Sum, Sliding Window
- [ ] Two Pointers, Sorting-based tricks  
- [ ] Problems:
  - Two Sum  
  - Maximum Subarray (Kadane’s Algo)  
  - Merge Sorted Arrays  
  - Move Zeroes  

📂 Folder: `arrays/`  
🧠 LeetCode Tags: [#array](https://leetcode.com/tag/array/)

---

### 3️⃣ **Strings**
- [ ] Character arrays vs Strings  
- [ ] Palindrome, Anagrams, Substrings  
- [ ] StringBuilder usage  
- [ ] Pattern problems (count, reverse, etc.)

📂 Folder: `strings/`  
🧠 LeetCode Tags: [#string](https://leetcode.com/tag/string/)

---

### 4️⃣ **Hashing**
- [ ] HashMap, HashSet fundamentals  
- [ ] Frequency counting, Pair sums  
- [ ] Problems:
  - Two Sum (HashMap)  
  - Subarray with 0 Sum  
  - Longest Consecutive Sequence  

📂 Folder: `hashing/`

---

### 5️⃣ **Sorting & Searching**
- [ ] Bubble, Selection, Insertion Sort  
- [ ] Merge Sort, Quick Sort  
- [ ] Binary Search + Variations  
- [ ] Problems:
  - First and Last Occurrence  
  - Search in Rotated Array  

📂 Folder: `sorting_searching/`

---

### 6️⃣ **Linked List**
- [ ] Singly & Doubly Linked List  
- [ ] Reverse, Detect Cycle, Middle Node  
- [ ] Merge Two Sorted Lists  

📂 Folder: `linkedlist/`

---

### 7️⃣ **Stacks & Queues**
- [ ] Stack using Array/LL  
- [ ] Queue using Stack  
- [ ] Next Greater Element  
- [ ] Valid Parentheses  

📂 Folder: `stacks_queues/`

---

### 8️⃣ **Recursion & Backtracking**
- [ ] Base & Recursive Cases  
- [ ] Subset/Permutation generation  
- [ ] Sudoku Solver  
- [ ] N-Queens  

📂 Folder: `recursion_backtracking/`

---

### 9️⃣ **Trees**
- [ ] Binary Tree, Binary Search Tree  
- [ ] Traversals (Inorder, Preorder, Postorder)  
- [ ] Height, Diameter, Path Sum  

📂 Folder: `trees/`

---

### 🔟 **Graphs**
- [ ] Adjacency List & Matrix  
- [ ] DFS, BFS  
- [ ] Shortest Path (Dijkstra, Floyd–Warshall)  
- [ ] Topological Sort  

📂 Folder: `graphs/`

---

### ⚙️ **Dynamic Programming**
- [ ] 1D & 2D DP  
- [ ] Memoization vs Tabulation  
- [ ] Classic Problems:
  - Fibonacci  
  - Knapsack  
  - Longest Common Subsequence  

📂 Folder: `dp/`

---

### 🏁 **Final Phase**
- [ ] Problem Patterns (Sliding Window, Binary Search on Answer, etc.)
- [ ] Systematic Revision
- [ ] Mock Interviews  
- [ ] Practice 50 top problems (Blind 75 List)

📂 Folder: `final_revision/`

---

## 💻 How to Run Programs

```bash
# From Android Studio (Run button)
Right-click → Main class → Run 'Main.main()'

# OR from terminal inside module:
cd dsa
./gradlew run --args="optionalArgs"
```

Example:
```java
package com.example.dsa.arrays;

public class TwoSum {
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] result = twoSum(nums, target);
        System.out.println(result[0] + ", " + result[1]);
    }

    public static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }
}
```

---

## 🗂️ Folder Structure

```
dsa/
 ├── build.gradle.kts
 ├── src/
 │    └── main/
 │         └── java/
 │              └── com/example/dsa/
 │                   ├── basics/
 │                   ├── arrays/
 │                   ├── strings/
 │                   ├── hashing/
 │                   ├── linkedlist/
 │                   ├── stacks_queues/
 │                   ├── recursion_backtracking/
 │                   ├── trees/
 │                   ├── graphs/
 │                   └── dp/
 └── README.md
```

---

## 📈 Tracking Progress

| Topic | Start Date | Completed | Remarks |
|--------|-------------|------------|----------|
| Arrays | 28 Oct | ⬜ | 2 Sum done |
| Strings | 30 Oct | ⬜ | - |
| Hashing | 4 Nov | ⬜ | - |

---

## 🧠 Resources
- [LeetCode DSA Sheet (Top 150)](https://leetcode.com/problem-list/top-interview-150/)
- [Striver’s SDE Sheet](https://takeuforward.org/interviews/strivers-sde-sheet-top-coding-interview-problems/)
- [GFG DSA Roadmap](https://www.geeksforgeeks.org/data-structures/)
