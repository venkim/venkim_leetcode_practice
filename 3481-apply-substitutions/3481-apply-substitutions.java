class Solution {
    private static final String DELIM = "%";
    public String applySubstitutions(List<List<String>> replacements, String text) {
        Map<String,String> replmap = new HashMap<>();
        for(List<String> repl: replacements){
            String src = repl.get(0);
            String dst = repl.get(1);
            replmap.put(src, dst);
        }

        while (text.indexOf(DELIM) != -1){
            StringBuilder sb = new StringBuilder();
            String[] toks = text.split(DELIM);
            for(int i = 0; i < toks.length; i++){
                if (replmap.containsKey(toks[i])){
                    sb.append(replmap.get(toks[i]));
                } else {
                    sb.append(toks[i]);
                }
            }
            text = sb.toString();
        }
        return text;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna