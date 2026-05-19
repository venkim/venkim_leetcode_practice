class Solution {
    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        int qlen = queries.length;
        List<String> rslt = new ArrayList<>();
        for(int i = 0; i < qlen; i++){
            String qrywd = queries[i];
            for(int j = 0; j < dictionary.length; j += 1){
                if (within2Match(qrywd, dictionary[j])){
                    rslt.add(qrywd);
                    break;
                }
            }
        }
        return rslt;
    }
    private boolean within2Match(String u, String v){
        if (u.equals(v)) return true;
        int editdis = 0;
        for(int i = 0 ; i < u.length(); i++){
            if (u.charAt(i) != v.charAt(i)){
                editdis += 1;
            }
        }
        if (editdis <= 2) return true;
        return false;
    }


}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna