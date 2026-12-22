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