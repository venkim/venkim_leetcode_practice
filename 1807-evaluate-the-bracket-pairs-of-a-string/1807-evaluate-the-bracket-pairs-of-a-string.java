class Solution {
    private static final char LFTBRK = '(';
    private static final char RGTBRK = ')';
    private static final char QUEST = '?';

    public String evaluate(String s, List<List<String>> knowledge) {
        Map<String,String> kvmap = new HashMap<>();
        for(List<String> kv: knowledge){
            kvmap.put(kv.get(0), kv.get(1));
        }       

        StringBuilder sb = new StringBuilder();
        boolean buffering = false;
        StringBuilder nest = new StringBuilder();
        for(char chq: s.toCharArray()){
            if (chq == LFTBRK){
                buffering = true;
            } else if (chq == RGTBRK){
                String nestVal = "" + QUEST;
                if (kvmap.containsKey(nest.toString())){
                    nestVal = kvmap.get(nest.toString());
                }
                sb.append( nestVal );
                nest = new StringBuilder();
                buffering = false;
            } else {
                if (buffering){
                    nest.append(chq);
                } else {
                    sb.append(chq);
                } 
            }
        }
        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna