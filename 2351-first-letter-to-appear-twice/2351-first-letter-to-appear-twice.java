class Solution {
    public char repeatedCharacter(String s) {
        Map<Character,List<Integer>> frqmap = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            char chq = s.charAt(i);
            frqmap.putIfAbsent(chq, new ArrayList<>());
            frqmap.get(chq).add( i );
        }

        char lchq = ' ';
        int  lpos =  s.length() * 2;
        for(Map.Entry<Character,List<Integer>> ent: frqmap.entrySet()){
            char chq = ent.getKey();
            List<Integer> lst = ent.getValue();
            if (lst.size() > 1){
                if (lst.get(1) < lpos){
                    lpos = lst.get(1);
                    lchq = chq;
                }
            }
        }
        return lchq;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna