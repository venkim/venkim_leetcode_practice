class Solution {
    private static final char LFTB = '(';
    private static final char RGTB = ')';
    public String reverseParentheses(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        Stack<Character> stk = new Stack<>();
        for(int i = 0; i < n; i++){
            char chq = s.charAt(i);
            if (chq == RGTB){
                // sb is used for reversing...
                sb.setLength(0);
                while (!stk.isEmpty() && stk.peek() != LFTB){
                    sb.append( stk.pop() );
                }
                // next POP that LEFT BRACKET
                stk.pop();

                // now reverse and add back to stack.
                for(int j = 0; j < sb.length(); j++){
                    stk.push( sb.charAt(j) );
                }
                sb.setLength(0);
            } else {
                stk.push( chq );
            }
        }

        sb.setLength(0);
        // now stk has the entire length in the right order....
        // so if you pop and append to sb - it will be in reverse
        while (!stk.isEmpty()){
            sb.append( stk.pop() );
        }
        // reverse it to get the correct order
        return sb.reverse().toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna