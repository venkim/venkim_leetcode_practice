class Solution {
    private static final char ONEX = '1';
    private static final char ZERO = '0';
    public String addBinary(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int m = a.length(), n = b.length();
        int aval = 0, bval = 0, carry = 0;
        int idx = m-1, jdx = n-1;
        while (idx >= 0 || jdx >= 0){
            aval = 0;
            if (idx >= 0){
                aval = a.charAt(idx) - '0';
                idx -= 1;
            }
            bval = 0;
            if (jdx >= 0){
                bval = b.charAt(jdx) - '0';
                jdx -= 1;
            }
            int sum = aval + bval + carry;
            sb.append(sum % 2);
            carry = 0;
            if (sum > 1){
                carry = 1;
            } else {
                carry = 0;
            }
        }
        if (carry != 0){
            sb.append(carry);
        }
        return sb.reverse().toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna