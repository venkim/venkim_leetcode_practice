class Solution {
    private static final String spchar = "!@#$";
    public int passwordStrength(String password) {
        int rslt = 0;
        Set<Character> seen = new HashSet<>();
        for(char chq: password.toCharArray()){
            if (chq >= 'a' && chq <= 'z'){
                if (seen.add(chq)){
                    rslt += 1;
                }
            } else if (chq >= 'A' && chq <= 'Z'){
                if (seen.add(chq)){
                    rslt += 2;
                }
            } else if (chq >= '0' && chq <= '9'){
                if (seen.add(chq)){
                    rslt += 3;
                }
            } else if (spchar.indexOf(chq) != -1){
                if (seen.add(chq)){
                    rslt += 5;
                }
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna