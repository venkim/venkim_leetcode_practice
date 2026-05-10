class Solution {
    public boolean isSubsequence(String s, String t) {
        if (s == null || s.length() == 0)
            return true;
        int sidx = 0, tidx = 0;
        int slen = s.length(), tlen = t.length();
        while (sidx < slen && tidx < tlen){
            // while no match increment tidx  only (t is the longer one)
            while (tidx < tlen && s.charAt(sidx) != t.charAt(tidx)){
                tidx += 1;
            }
            // while came out because t ran out
            if (tidx >= tlen) return false;
            // while came out because - there was a match at sidx 
            // then go to next character to compare
            sidx += 1;
            tidx += 1;
            if (sidx == slen) return true;
        }
        return false;
    }
}