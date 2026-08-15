class Solution {
    public int maximumLengthSubstring(String s) {
        Map<Character,Integer> frqmap = new HashMap<>();
        int lft = 0, rgt = 0; 
        int rslt = 0;
        for(rgt = 0; rgt < s.length(); rgt++){
            char chq = s.charAt(rgt);
            frqmap.put(chq, 1 + frqmap.getOrDefault(chq, 0));
            while (frqmap.get(chq) > 2){
                char roll = s.charAt(lft);
                frqmap.put(roll, frqmap.get(roll) - 1);
                lft++;
            }
            rslt = Math.max(rslt, rgt - lft + 1);
        }   
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna