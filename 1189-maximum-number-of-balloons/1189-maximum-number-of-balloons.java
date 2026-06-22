class Solution {
    public int maxNumberOfBalloons(String text) {
        int[] frq = new int[26];
        for(char chq: text.toCharArray()){
            frq[chq - 'a'] += 1;
        }

        int frqb = frq[1];
        int frqa = frq[0];

        int frql = frq['l' - 'a'];
        int frqo = frq['o' - 'a'];
        int frqn = frq['n' - 'a'];

        int numword = Math.min(frqa, frqb);
        numword = Math.min(numword, frql/2);
        numword = Math.min(numword, frqo/2);
        numword = Math.min(numword, frqn);

        return numword;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna