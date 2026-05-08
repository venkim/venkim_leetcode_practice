class Solution {

    // 12345
    // 12
    //  5 - 2 = 3
    public int strStr(String haystack, String needle) {
        int n = needle.length();
        int m = haystack.length();
        for(int i = 0; i <= m - n; i++){
            int hayidx = i;
            int j = 0;
            for(j = 0; j < n; j++){
                if (haystack.charAt(hayidx) != needle.charAt(j)){
                    break;
                }
                hayidx += 1;
            }
            if (j == n) return i;
        }
        return -1;
    }
}