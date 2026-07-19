class Solution {
    public String removeDuplicateLetters(String s) {
        Stack<Character> stk = new Stack<>();

        Set<Character> seen = new HashSet<>();
        // this will let us know if there are more instances of s[i] left in s
        Map<Character,Integer> last_occurence = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            last_occurence.put(s.charAt(i), i);
        }

        for(int i = 0; i < s.length(); i++){
            char chq = s.charAt(i);
            if (!seen.contains(chq)){
                while (!stk.isEmpty() && chq < stk.peek() && last_occurence.get(stk.peek()) > i){
                    seen.remove( stk.pop() );
                }
                seen.add(chq);
                stk.push( chq );
            }
        }
        StringBuilder sb = new StringBuilder(stk.size());
        for(Character chq: stk){
            sb.append( chq.charValue() );
        }
        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna