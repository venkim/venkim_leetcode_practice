class Solution {
    private static final char LFTBRK = '(';
    private static final char RGTBRK = ')';
    public int longestValidParentheses(String s) {
        if (s == null || s.isEmpty())
            return 0;
        int n = s.length();
        int lft = 0, rgt = 0, maxlen = 0;
        for(int i = 0; i < n; i++){
            char chq = s.charAt(i);
            if (chq == LFTBRK){
                lft += 1;
            } else {
                rgt += 1;
            }
            if (lft == rgt){
                maxlen = Math.max(maxlen, 2*lft);
            } else if (rgt > lft){
                lft = rgt = 0;
            }
        }
        lft = rgt = 0;
        for(int i = n-1; i >= 0; i--){
            char chq = s.charAt(i);
            if (chq == RGTBRK){
                rgt += 1;
            } else {
                lft += 1;
            }
            if (rgt == lft){
                maxlen = Math.max(maxlen, 2*rgt);
            } else if (lft > rgt){
                lft = rgt = 0;
            }
        }
        return maxlen;
        
    }
}