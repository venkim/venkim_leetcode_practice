class Solution {
    public int numberOfSpecialChars(String word) {
        int rslt = 0;
        for(char chq = 'a'; chq <= 'z'; chq += 1){
            int loidx = word.lastIndexOf(chq);
            int hiidx = word.indexOf(chq + ('A' - 'a'));
            if (loidx == -1 || hiidx == -1)
                continue;
            if (loidx < hiidx)
                rslt += 1;
        }
        return rslt;
        
    }
    private boolean isLowerCase(char u){
        if ('a' <= u && u <= 'z')
            return true;
        return false;
    }
    private boolean isUpperCase(char u){
        if ('A' <= u && u <= 'Z')
            return true;
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna