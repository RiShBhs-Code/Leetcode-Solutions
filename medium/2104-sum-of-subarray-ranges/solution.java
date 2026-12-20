class Solution {
    public long subArrayRanges(int[] nums) {

        long ans = 0 ;

        for(int i = 0 ;  i < nums.length - 1  ; i++) {
            int max = Math.max(nums[i] , nums[i+1]);
            int min = Math.min(nums[i] , nums[i+1]);
            long range = max - min ;
            for(int j = i+1 ; j < nums.length ; j++){

                if(nums[j] <= max  && nums[j] >= min ) 
                    ans += range;
                else if(nums[j] >= max) {
                    range = nums[j] - min ;
                    ans += range;
                    max = nums[j];
                } else {
                    range = max - nums[j];
                    ans += range;
                    min = nums[j];
                }
            }
        }

        return ans;
        
    }
}