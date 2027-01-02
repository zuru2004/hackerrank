# Minimum Window Substring

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given two strings `s` and `t` of lengths `m` and `n` respectively, return *the **minimum window*** ***substring** **of *`s`* such that every character in *`t`* (** including duplicates**) is included in the window *. If there is no such substring, return* the empty string *`""`.

The testcases will be generated such that the answer is **unique**.

 

Original
Java
 **Example 1:** 

```
Input: s = "ADOBECODEBANC", t = "ABC"
Output: "BANC"
Explanation: The minimum window substring "BANC" includes 'A', 'B', and 'C' from string t.

```

 **Example 2:** 

```
Input: s = "a", t = "a"
Output: "a"
Explanation: The entire string s is the minimum window.

```

 **Example 3:** 

```
Input: s = "a", t = "aa"
Output: ""
Explanation: Both 'a's from t must be included in the window.
Since the largest window of s only has one 'a', return empty string.

```

 

 **Constraints:** 

- `m == s.length`
- `n == t.length`
- `1 <= m, n <= 105`
- `s` and `t` consist of uppercase and lowercase English letters.

 

 **Follow up:** Could you find an algorithm that runs in `O(m + n)` time?

## Solution

**Language:** Java  
**Runtime:** 20 ms (beats 35.58%)  
**Memory:** 45.9 MB (beats 50.49%)  
**Submitted:** 2027-01-02T12:46:20.994Z  

```java
class Solution {
    public String minWindow(String s, String t) {
        if (s.isEmpty() || t.isEmpty() || s.length() < t.length())
            return "";
        Map<Character, Integer> res = new HashMap<>();
        for (char c : t.toCharArray()) {
            res.put(c, res.getOrDefault(c, 0) + 1);
        }
        int low = 0, diff = Integer.MAX_VALUE, matched = 0, minstart = 0;
        for (int high = 0; high < s.length(); high++) {
            char right = s.charAt(high);
            if (res.containsKey(right)) {
                res.put(right, res.get(right) - 1);
                if (res.get(right) >= 0)
                    matched++;
            }
            while (matched == t.length()) {
                int len = high - low + 1;
                if (len < diff) {
                    diff = len;
                    minstart = low;
                }
                char left = s.charAt(low);
                if (res.containsKey(left)) {
                    res.put(left, res.get(left) + 1);
                    if (res.get(left) > 0)
                        matched--;
                }
                low++;
            }
        }
        return diff == Integer.MAX_VALUE ? "" : s.substring(minstart, minstart + diff);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/minimum-window-substring/)