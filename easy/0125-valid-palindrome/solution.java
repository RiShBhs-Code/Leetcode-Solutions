class Solution {
    public boolean isPalindrome(String s) {
        
        String st = s.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");

        if (st.length() == 0) return true;

        int l = 0 , r = st.length() -1;
        System.out.println(st);

        while(l <= r) {
            if(st.charAt(l) != st.charAt(r)) return false;
            l++;
            r--;
        }

        return true;

    }
}