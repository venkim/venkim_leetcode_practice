class Solution {
    public int numberOfSpecialChars(String word) {
        int diff = 'A' - 'a';
        Set<Character> uniq = new HashSet<>();
        for(char chq: word.toCharArray()){
            if (chq >= 'a' && chq <= 'z'){
                if (word.indexOf( (char)(chq + diff)) != -1){
                    uniq.add(chq);
                }
            }
        }
        return uniq.size();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna