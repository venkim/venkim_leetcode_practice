class Solution {
    public char repeatedCharacter(String s) {
        Set<Character> cset = new HashSet<>();
        for(char chq: s.toCharArray()){
            if (cset.contains(chq)){
                return chq;
            }
            cset.add(chq);
        }
        return ' '; 
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna