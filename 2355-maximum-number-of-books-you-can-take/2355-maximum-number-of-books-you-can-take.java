class Solution {
    public long maximumBooks(int[] books) {
        int n = books.length;

        Stack<Integer> stk = new Stack<>();
        long[] dp = new long[n];

        for(int i = 0; i < n; i++){
            while (!stk.isEmpty() && books[stk.peek()] - stk.peek() >= books[i] - i){
                stk.pop();
            }

            // compute 
            if (stk.isEmpty()){
                dp[i] = calculatesum(books, 0, i);
            } else {
                int j = stk.peek();
                dp[i] = dp[j] + calculatesum(books, j + 1, i);
            }
            stk.push(i);
        }
        return Arrays.stream(dp).max().getAsLong();
    }
    private long calculatesum(int[] books, int lft, int rgt){
        long cnt = Math.min(books[rgt], rgt - lft + 1);
        return (2 * books[rgt] - (cnt -1)) * cnt / 2;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna