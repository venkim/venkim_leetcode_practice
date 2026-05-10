class Solution {
    private static final char DOTX = '.';
    private static final char STAR = '*';
    public boolean isMatch(String s, String p) {
        if (p.isEmpty()) return s.isEmpty();
        boolean fmatch = !s.isEmpty() && 
            (s.charAt(0) == p.charAt(0) || p.charAt(0) == DOTX);
        
        if (p.length() >= 2 && p.charAt(1) == STAR){
            boolean nomatchstar = isMatch(s, p.substring(2) );
            boolean matchstar = fmatch && isMatch(s.substring(1), p);
            return nomatchstar || matchstar;
        } else {
            return fmatch && isMatch(s.substring(1), p.substring(1));
        }
        
    }
}