class Solution {
    public String shortestBeautifulSubstring(String s, int k) {
        int numones = getOnes(s);
        if (numones < k) return "";
        int n = s.length();
        String rslt = s;
        List<String> lst = new ArrayList<>();
        int lft = 0, rgt = 0, cnt = 0;
        for(rgt = 0; rgt < s.length(); rgt += 1){
            char chq = s.charAt(rgt);
            if (chq == '1') cnt += 1;
            // smallest length still cnt is at least k
            while (cnt > k || s.charAt(lft) == '0'){
                cnt -= s.charAt(lft) - '0';
                lft += 1;
            }
            if (cnt == k){
                String t = s.substring(lft, rgt + 1);
                if (t.length() < rslt.length() || 
                    (t.length() == rslt.length() &&
                    t.compareTo(rslt) < 0)){
                    rslt = t;
                }
            }
        }
       
        return rslt;
    }
    private int getOnes(String s){
        int cnt = 0;
        for(char chq : s.toCharArray()){
            if (chq == '1')
                cnt += 1;
        }
        return cnt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna