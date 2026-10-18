## 01. Introduction to Trees

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/introduction-to-trees/1)

### Problem Description

**Task:** Given an integer i. Print the maximum number of nodes on level i of a binary tree.

> **Note:** The level of a binary tree starts with 1 (i.e., level 1 contains the root of the tree, level 2 contains the children of the root, and so on).

#### Examples

##### Example 1

- **Input:**
```text
5
```
- **Output:**
```text
16Explanation: The maximum number of nodes at level 5 is 16.
```

##### Example 2

- **Input:**
```text
1
```
- **Output:**
```text
1Explanation: The maximum number of nodes at level 1 is 1.
```

#### Constraints

- **1.** `1 <= i <= 20`

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(1)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2026-10-18 13:24:40
- **Status:** Correct
- **Marks:** 2

```java
class Solution{
    static int countNodes(int i){
        
        
        return (int)Math.pow(2, i-1);
        
    }
}
```

*Generated on: 10/18/2026, 1:26:43 PM*