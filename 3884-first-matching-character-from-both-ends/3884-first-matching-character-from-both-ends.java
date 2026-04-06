class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int i = 0;
        while (i <= n/2){
            int j = n - i - 1;
            if (s.charAt(i) == s.charAt(j))
                return i;
            i += 1;
        }
        return -1;
    }
}