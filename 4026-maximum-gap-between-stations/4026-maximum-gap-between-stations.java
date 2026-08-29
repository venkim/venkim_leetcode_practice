class Solution {
    public int maximumGap(String skill, String station) {
        int skilllen = skill.length();
        int statnlen = station.length();

        int[] lft = new int[skilllen];
        int j = -1;
        for(int i = 0; i < skilllen; i++){
            char chq = skill.charAt(i);
            lft[i] = j = station.indexOf(chq, j+1);
        }

        int[] rgt = new int[skilllen];
        j = statnlen;
        for(int i = skilllen - 1; i >= 0; i--){
            char chq = skill.charAt(i);
            rgt[i] = j = station.lastIndexOf(chq, j-1);
        }
        int res = 0;
        for(int i = 0; i < skilllen - 1; i++){
            res = Math.max(res, rgt[i+1] - lft[i]);
        }
        return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna