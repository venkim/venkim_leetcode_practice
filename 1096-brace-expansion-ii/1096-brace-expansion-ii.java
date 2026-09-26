class Solution {
    String expression;
    int idx;
    public List<String> braceExpansionII(String expression) {
        this.expression = expression;
        this.idx = 0;

        Set<String> rslt = parseExpression();
        List<String> curr = new ArrayList<>(rslt);
        Collections.sort(curr);
        return curr;    
    }
    private Set<String> parseExpression(){
        Set<String> rslt = new HashSet<>();
        while (idx < expression.length() &&
                expression.charAt(idx) != '}'){
            Set<String> term = parseTerm();
            rslt.addAll(term);
            if (idx < expression.length() &&
                expression.charAt(idx) == ','){
                    idx++;
            }            
        }
        return rslt;
    }
    private Set<String> parseTerm(){
        Set<String> rslt = new HashSet<>();
        rslt.add("");

        while (idx < expression.length()){
            char chq = expression.charAt(idx);
            if (chq == '}' || chq == ','){
                break;
            }
            Set<String> factor;
            if (chq == '{'){
                idx += 1;
                factor = parseExpression();
                idx += 1;
            } else {
                idx += 1;
                factor = new HashSet<>();
                factor.add(String.valueOf(chq));
            }
            rslt = concatenate(rslt, factor);
        }
        return rslt;
    }
    // Returns the Cartesian-product concatenation of two sets.
    private Set<String> concatenate(Set<String> first, Set<String> second) {
        Set<String> result = new HashSet<>();

        for (String a : first) {
            for (String b : second) {
                result.add(a + b);
            }
        }

        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna