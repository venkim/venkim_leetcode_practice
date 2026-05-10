class Solution {
    // t is longer
    public boolean isSubsequence(String s, String t) {
        if (s == null || s.isEmpty())
            return true;
        int slen = s.length(), tlen = t.length();
        int sidx = 0, tidx = 0;
        while (sidx < slen && tidx < tlen){
            // look for first match between t and s
            while (tidx < tlen && s.charAt(sidx) != t.charAt(tidx)){
                tidx += 1;
            }
            // no match
            if (tidx >= tlen) return false;
            // there was a match 
            sidx += 1;  // look for next char of s
            tidx += 1;  // position tidx for next character after match

            if (sidx == slen) return true;  // fully matched
        }
        return false;
    }
}