class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        int lo = 0, hi = n- 1;
        while (lo < hi){
            while (lo < hi && !Character.isLetterOrDigit(s.charAt(lo)))
                lo += 1;
            while (lo < hi && !Character.isLetterOrDigit(s.charAt(hi)))
                hi -= 1;
            if (lo >= hi) break;
            if (Character.toLowerCase(s.charAt(lo)) != Character.toLowerCase(s.charAt(hi)))
                return false;
            lo += 1;
            hi -= 1;
        }   
        return true;
    }
}