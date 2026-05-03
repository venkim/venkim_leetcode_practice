class Solution {
    public boolean isSubsequence(String s, String t) {
        int sidx = 0, tidx = 0;
        int slen = s.length(), tlen = t.length();
        if (slen == 0) 
            return true;
        while (tidx < tlen){
            if (sidx < slen && tidx < tlen && s.charAt(sidx) == t.charAt(tidx)){
                sidx += 1;
                tidx += 1;
            } else {
                tidx += 1;
            }
        }
        if (sidx == slen) return true;
        return false;
        
    }
}