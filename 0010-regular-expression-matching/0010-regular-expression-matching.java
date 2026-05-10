class Solution {
    private static final char DOTX = '.';
    private static final char STAR = '*';
    public boolean isMatch(String s, String p) {
        if (p.isEmpty()) return s.isEmpty();
        boolean fmatch = (!s.isEmpty() && 
            (s.charAt(0) == p.charAt(0) || p.charAt(0) == DOTX));

        if (p.length() >= 2 && p.charAt(1) == STAR){
            // consider the X* as nothing matched on s
            boolean nostar_match = isMatch(s, p.substring(2));
            // first char consider match - but leave open the p - for further match
            boolean starm_match = fmatch && isMatch(s.substring(1), p);
            return nostar_match || starm_match;
        } else {
            return fmatch && isMatch(s.substring(1), p.substring(1));
        }
    }
}