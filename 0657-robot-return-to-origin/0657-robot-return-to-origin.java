class Solution {
    private static final String dirs = "LRUD";
    public boolean judgeCircle(String moves) {
        int[] cnt = new int[4];
        int n = moves.length();
        for(int i = 0; i < n; i++){
            int idx = dirs.indexOf(moves.charAt(i));
            if (idx % 2 == 0){
                cnt[idx] += 1;
            } else {
                cnt[idx] -= 1;
            }
        }
        int lateral = cnt[0] + cnt[1];
        int updownx = cnt[2] + cnt[3];
        if (lateral == 0 && updownx == 0)
            return true;
        return false;
        
    }
}