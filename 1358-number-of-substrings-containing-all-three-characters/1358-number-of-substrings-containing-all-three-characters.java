class Solution {
    public int numberOfSubstrings(String s) {
        int n = s.length();

        int rslt = 0, lft = 0, rgt = 0;
        Map<Character,Integer> frqmap = new HashMap<>();
        for(rgt = 0; rgt < n; rgt += 1){
            char chq = s.charAt(rgt);
            frqmap.put(chq, 1 + frqmap.getOrDefault(chq, 0));
            while (frqmap.size() >= 3){
                // System.out.println("frqmap is " + frqmap + " rgt = " + rgt + " frq sz " + frqmap.size());
                rslt += (n - rgt);
                if (lft < rgt){
                    char rolloff = s.charAt(lft++);
                    // System.out.println("lft is " + lft + " rolloff is " + rolloff);
                    frqmap.put(rolloff, frqmap.get(rolloff) - 1);
                    if (frqmap.get(rolloff).intValue() == 0){
                        frqmap.remove(rolloff);
                    }
                    // System.out.println("lft is " + lft + " rgt is " + rgt + "rslt = " + rslt + " sz = " + frqmap.size());
                }
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna