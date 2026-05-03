class Solution {
    int n;
    private static final char LFTBRK = '(';
    private static final char RGTBRK = ')';
    public List<String> generateParenthesis(int n) {
        this.n = n;
        List<String> rslt = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        helper(0, 0, sb, rslt);
        return rslt;
    }
    private void helper(int lft, int rgt, StringBuilder sb, List<String> rslt){
        if (lft > n || rgt > n){
            return;
        }
        if (lft == n && lft == rgt){
            rslt.add(sb.toString());
            return;
        }
        if (lft < n){
            sb.append(LFTBRK);
            helper(lft + 1, rgt, sb, rslt);
            sb.setLength(sb.length() - 1);
        }
        if (rgt < lft && lft <= n){
            sb.append(RGTBRK);
            helper(lft, rgt + 1, sb, rslt);
            sb.setLength(sb.length() - 1);
        }
    }
}