func toggleLightBulbs(bulbs []int) []int {

    var arr [101]int

    for i := 0 ; i < len(bulbs) ; i++ {
        if(arr[bulbs[i]] == 1) {
            arr[bulbs[i]] = 0 
        } else {
            arr[bulbs[i]] = 1  
        }
    }

    var ans []int 

    for i := 1 ; i < len(arr) ; i++ {
        if(arr[i] != 0) {
            ans = append(ans , i)
        }
        
    }

    return ans

}