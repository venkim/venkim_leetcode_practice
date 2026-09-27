class Solution {
    private static final char LFTB = '(';
    private static final char RGTB = ')';
    public String reverseParentheses(String s) {
        int n = s.length();
        Stack<Character> stk = new Stack<>();

        StringBuilder sb = new StringBuilder();
        StringBuilder temp = new StringBuilder();
        for(int i = 0; i < n; i++){
            char chq = s.charAt(i);
            if (chq == RGTB){
                while (!stk.isEmpty() && stk.peek() != LFTB){
                    sb.append(stk.pop());
                }
                // pop that LEFT Bracket
                stk.pop();

                for(int j = 0; j < sb.length(); j++){
                    stk.push( sb.charAt(j) );
                }
                sb.setLength(0);
            } else {
                stk.push(chq);
            }
        }

        sb.setLength(0);
        while (!stk.isEmpty()){
            sb.append( stk.pop() );
        }
        return sb.reverse().toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna