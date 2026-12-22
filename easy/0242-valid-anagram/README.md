# Valid Anagram

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.

 

Original
Java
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

**Language:** Java  
**Runtime:** 14 ms (beats 30.24%)  
**Memory:** 46.1 MB (beats 15.66%)  
**Submitted:** 2026-12-22T14:12:09.992Z  

```java
class Solution {
    public boolean isAnagram(String s, String t) {
        
        HashMap<Character , Integer > map = new HashMap<>();

        HashMap<Character , Integer > mt = new HashMap<>();

        for(char c : s.toCharArray()) {
            map.put(c , map.getOrDefault(c , 0)  + 1  );
        }

        for(char ch : t.toCharArray()) {
            mt.put(ch , mt.getOrDefault(ch , 0) + 1);
        }

        if (mt.equals(map) ) return true;

        return false;


    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-anagram/)