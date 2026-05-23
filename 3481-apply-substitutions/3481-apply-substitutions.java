class Solution {
    private static final String PERCENT = "%";
    public String applySubstitutions(List<List<String>> replacements, String text) {
        Map<String,String> reps = new HashMap<>();
        for(int i = 0;i < replacements.size(); i++){
            List<String> onerep = replacements.get(i);
            reps.put(onerep.get(0) , onerep.get(1));
        }

        while (text.contains(PERCENT)){
            StringBuilder sb = new StringBuilder();
            String[] toks = text.split(PERCENT);
            for(int i = 0; i < toks.length; i++){
                if (i % 2 == 0){
                    sb.append(toks[i]);
                } else {
                    sb.append(reps.get(toks[i]));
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