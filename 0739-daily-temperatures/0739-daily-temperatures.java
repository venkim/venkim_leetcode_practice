class Solution {
    public int[] dailyTemperatures(int[] temps) {
        int n = temps.length;
        int[] rslt = new int[n];
        Stack<Integer> stk = new Stack<>();
        for(int i = 0; i < n; i++){
            while (!stk.isEmpty() && 
                    temps[stk.peek()] < temps[i]){
                rslt[stk.peek()] = i - stk.peek() ;
                stk.pop();
            }
            stk.push(i);
        }
        return rslt;
    }
}