# Valid Anagram

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.

 

Original
Go
**Example 1:**

**Input:** s = "anagram", t = "nagaram"

**Output:** true

**Example 2:**

**Input:** s = "rat", t = "car"

**Output:** false

 

**Constraints:**

- 1 <= s.length, t.length <= 5 * 104
- s and t consist of lowercase English letters.

 

**Follow up:** What if the inputs contain Unicode characters? How would you adapt your solution to such a case?

## Solution

**Language:** Go  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 5.4 MB (beats 49.56%)  
**Submitted:** 2026-12-22T14:31:30.918Z  

```go
func isAnagram(s string, t string) bool {


    if len(s) != len(t) {
        return false
    }
    
    freq := make([]int , 26)

    for i := 0 ; i < len(s) ; i++ {
        freq[s[i] - 'a']++;
        freq[t[i] - 'a']--;
    }

    for _ , i := range freq {
        if i != 0 {
            return false
        }
        
    }

    return true;
    
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-anagram/)