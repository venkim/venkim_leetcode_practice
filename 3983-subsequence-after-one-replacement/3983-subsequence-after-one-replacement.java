class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int slen = s.length(), tlen = t.length();

        // keep two pointers normal -- maintains full match index 
        // only if each char up until that index matches
        int normal = 0;
        // change stands for a pointer - with one mismatch
        // remember with one mismatch will always be ahead of normal 
        // since you are allowing one cheat.
        int change = 0;

        for(int i = 0; i < tlen; i++){
            char tchq = t.charAt(i);

            int savnormal = normal, savchange = change;
            // normal transition
            if (savnormal < slen && s.charAt(savnormal) == tchq){
                normal += 1;
            }

            // change -- perfect match with change - so can increment change
            if (change < slen && s.charAt(savchange) == tchq){
                change = Math.max(savchange + 1, change);
            }
            // irrespective of match - one more then normal for change
            // normal matches perfect upto savnoral - so change an be one more than that
            change = Math.max(change, savnormal + 1);

            if (normal == slen || change == slen){
                return true;
            }
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna