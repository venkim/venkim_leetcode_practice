class Solution {

    public String mapWordWeights(String[] words, int[] weights) {
        StringBuilder sb = new StringBuilder();
        for(String wd: words){
            int sumwgt = getWeight(wd, weights);
            int modwgt = sumwgt % 26;
            int remmod = 26 - modwgt;
            sb.append((char)('a' + remmod - 1));
        }
        return sb.toString();
    }
    private int getWeight(String word, int[] weights){
        int sum = 0;
        for(char chq : word.toCharArray()){
            int idx = chq - 'a';
            sum += weights[idx];
        }
        return sum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna