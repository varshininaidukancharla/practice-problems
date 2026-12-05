# Subsets

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums` of  **unique**  elements, return  *all possible*   *subsets*   *(the power set)*.

The solution set  **must not**  contain duplicate subsets. Return the solution in  **any order**.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,3]
Output: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]

```

 **Example 2:** 

```
Input: nums = [0]
Output: [[],[0]]

```

 

 **Constraints:** 

- 1 <= nums.length <= 10
- -10 <= nums[i] <= 10
- All the numbers of nums are unique.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 96.61%)  
**Memory:** 43.9 MB (beats 35.37%)  
**Submitted:** 2026-12-05T04:46:51.521Z  

```java
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n= nums.length;
        int m=1<<n;
        List<List<Integer>> list = new ArrayList<>();
        for(int i=0;i<m;i++){
            List<Integer> a= new ArrayList<>();
            for(int j=0;j<n;j++){
                if((i>>j)%2==1){
                    a.add(nums[j]);
                }
        
            }
            list.add(a);

        }
        return list;
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/subsets/)