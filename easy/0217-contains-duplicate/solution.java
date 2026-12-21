class Solution {
    public boolean containsDuplicate(int[] nums) {

        Map<Integer , Integer> m = new HashMap<>();


        for(int num : nums) {
            m.put( num , m.getOrDefault(num,0)+1);
            if (m.get(num) > 1) return true; 
        }

        return false;
        
    }
}