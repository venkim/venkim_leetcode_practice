class Solution {

    // 2 3 8 8 8 7
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Stack<Integer> stk = new Stack<>();
        stk.push(-1);

        int maxArea = 0;
        for(int i = 0; i < n; i++){
           
                while (stk.peek() != -1 && heights[stk.peek()] >= heights[i]){
                    // hit a right boundary for previous height
                    int curhgt = heights[stk.pop()];
                    int rgtboundary = i;
                    int lftboundary = stk.peek();
                    int curwid = rgtboundary - lftboundary - 1;
                    maxArea = Math.max(maxArea, curwid * curhgt);
                }
                stk.push(i);
            
        }
        // if heights are in increasing order - you will have a stack.
        while (stk.peek() != -1){
            int curhgt = heights[stk.pop()];
            int rgtboundary = n;
            int lftboundary = stk.peek();
            int curwid = rgtboundary - lftboundary - 1;
            maxArea = Math.max(maxArea, curwid * curhgt);
        }
        return maxArea;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna