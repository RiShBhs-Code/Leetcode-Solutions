func twoSum(nums []int, target int) []int {

    seen := make(map[int]int)

    for i := 0 ; i < len(nums) ; i++ {
        if val , ok := seen[target - nums[i]] ; ok {
            return []int {val , i }
        }

        seen[nums[i]] = i 
    }

    return []int {}
    
}