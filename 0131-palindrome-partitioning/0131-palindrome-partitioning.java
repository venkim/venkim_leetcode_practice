class Solution {
    String s;
    int n;
    public List<List<String>> partition(String s) {
        this.s = s;
        this.n = s.length();
        List<List<String>> rslt = new ArrayList<>();
        helper(0, new ArrayList<String>(), rslt);
        return rslt;
    }
    private void helper(int sta, List<String> cur, List<List<String>> rslt){
        if (sta == n){
            rslt.add(new ArrayList<>(cur));
            return;
        }
        for(int i = sta; i < n; i++){
            if (isPalin(sta, i)){
                cur.add(s.substring(sta, i+1));
                helper(i+1, cur, rslt);
                cur.remove( cur.size() - 1);
            }
        }
    }
    private boolean isPalin(int u, int v){
        int lo = u, hi = v;
        while (u < v){
            if (s.charAt(u) != s.charAt(v))
                return false;
            u++;
            v--;
        }
        return true;
    }
}