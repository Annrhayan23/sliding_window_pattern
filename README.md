
# 📘 Sliding Window Pattern

## 🚀 Overview

The **Sliding Window Pattern** is an optimized technique used to solve problems involving **contiguous subarrays or substrings**.

Instead of using nested loops (**O(n²)**), this approach reduces time complexity to **O(n)** by maintaining a dynamic window that slides over the data.

---

## 🧠 When to Use

Use this pattern when:

* Working with **arrays or strings**
* Problems involve **subarrays / substrings**
* Need to compute:

  * Maximum / Minimum sum
  * Longest / Shortest substring
  * Count of valid subarrays
* Common keywords:

  ```
  longest, shortest, maximum, minimum, substring, subarray
  ```

---

## ⚙️ Types of Sliding Window

### 1️⃣ Fixed Size Window

Window size remains constant.

#### 🔹 Example:

Maximum sum of subarray of size `k`

```java
int windowSum = 0;

// first window
for (int i = 0; i < k; i++) {
    windowSum += arr[i];
}

int maxSum = windowSum;

// slide window
for (int i = k; i < arr.length; i++) {
    windowSum += arr[i];       // add next element
    windowSum -= arr[i - k];   // remove previous element
    maxSum = Math.max(maxSum, windowSum);
}
```

---

### 2️⃣ Variable Size Window

Window size changes based on conditions.

#### 🔹 Example:

Longest substring with at most `k` distinct characters

```java
Map<Character, Integer> map = new HashMap<>();
int start = 0, maxLength = 0;

for (int end = 0; end < s.length(); end++) {
    char c = s.charAt(end);
    map.put(c, map.getOrDefault(c, 0) + 1);

    while (map.size() > k) {
        char left = s.charAt(start);
        map.put(left, map.get(left) - 1);
        if (map.get(left) == 0) map.remove(left);
        start++;
    }

    maxLength = Math.max(maxLength, end - start + 1);
}
```

---

## 🔑 Core Idea

```
Expand → Check → Shrink → Update
```

* **Expand** → move `end` pointer
* **Shrink** → move `start` pointer
* **Check condition** → decide when to shrink
* **Update result** → track answer

---

## 🔥 Common Problems

* Longest substring without repeating characters
* Longest substring with k distinct characters
* Maximum sum subarray of size k
* Minimum size subarray sum
* Count anagrams in a string

---

## 🧠 Data Structures Used

| Use Case           | Data Structure |
| ------------------ | -------------- |
| Unique elements    | HashSet        |
| Frequency tracking | HashMap        |
| Sum calculations   | Variables      |

---

## ⚡ Time Complexity

```
O(n)
```

Each element is processed at most twice:

* Once when expanding (`end`)
* Once when shrinking (`start`)

---

## ❗ Common Mistakes

* Using `if` instead of `while` for shrinking
* Forgetting to update result inside loop
* Incorrect window size condition
* Not removing elements when frequency becomes 0
* Confusing fixed vs variable window

---

## 🎯 Key Insight

> “Keep expanding the window. If the condition breaks, shrink it. Track the best result.”

---

## 💡 Quick Template

```java
for (int end = 0; end < n; end++) {

    // expand window

    while (condition breaks) {
        // shrink window
        start++;
    }

    // update result
}
```

---

## 📌 Conclusion

The Sliding Window Pattern is a **must-know technique** for coding interviews and competitive programming. Mastering it helps you solve problems efficiently with optimal time complexity.


