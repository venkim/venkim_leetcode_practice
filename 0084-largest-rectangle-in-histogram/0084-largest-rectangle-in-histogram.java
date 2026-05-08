class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stk = new Stack<>();
        stk.push(-1);
        int n = heights.length;
        int maxArea = 0;
        for(int i = 0; i < n; i++){
            if (stk.peek() == -1 || heights[i] > heights[stk.peek()]){
                stk.push(i);    // greater heights
            } else {
                // encountered a smaller height
                while (stk.peek() != - 1 && heights[i] <= heights[stk.peek()]){
                    int curhgt = heights[stk.pop()];
                    int curwid = i - stk.peek() - 1;
                    maxArea = Math.max(maxArea, curhgt * curwid);
                }

                stk.push(i);
            }
        }

        while (stk.peek() != -1){
            int curhgt = heights[stk.pop()];
            int curwid = n - stk.peek() - 1;
            maxArea = Math.max(maxArea, curhgt * curwid);
        }

        return maxArea;
    }
}