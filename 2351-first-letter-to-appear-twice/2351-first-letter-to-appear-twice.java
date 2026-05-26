class Solution {
    public char repeatedCharacter(String s) {
        int[] lpos = new int[26];
        Arrays.fill(lpos, -1);

        char anschar = ' ';
        int  anspos = -1;
        Set<Character> cset = new HashSet<>();
        for(int i = 0; i < s.length(); i++){
            char chq = s.charAt(i);
            if (lpos[chq - 'a'] != -1){
                continue;
            }
            if (cset.contains(chq)){
                lpos[chq - 'a'] = i;
                if (anspos == -1){
                    anschar = chq;
                    anspos = i;
                    break;
                }
            }
            cset.add(chq);
        }
        return anschar;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna