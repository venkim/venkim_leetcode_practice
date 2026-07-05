class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int slen = s.length(), tlen = t.length();

        // change tracks with one chat, normal with no cheat
        int change = 0, normal = 0;
        for(int tidx = 0; tidx < tlen; tidx += 1){
            char chq = t.charAt(tidx);

            int savchange = change, savnormal = normal;

            // transition on change when match
            // change will always be >= normal
            if (savchange < slen && s.charAt(savchange) == chq)
                change = savchange + 1;
            
            // either change or savnormal + 1 (again change >= normal + 1)
            if (savnormal < slen)
                change = Math.max(change, savnormal + 1);

            if (savnormal < slen && chq == s.charAt(normal))
                normal = savnormal + 1;

            if (normal == slen || change == slen)
                return true;

        }
        return false;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna