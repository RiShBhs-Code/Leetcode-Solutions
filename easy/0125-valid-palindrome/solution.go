func isPalindrome(s string) bool {
    

    var st strings.Builder

    st.Grow(len(s))

    for i := 0 ; i < len(s) ; i++ {
        ch := s[i] 
        if ( ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z' || ch >= '0' && ch <= '9') {
            st.WriteByte(ch)
        }
    }


    ms := st.String()
    ns := strings.ToLower(ms)

    l := 0 
    r := len(ns) - 1 

    for l <= r {
        if ns[l] != ns[r] {
            return false
        }
        l++
        r--
    }
    return true
}