class MaxStack {
    TreeSet<int[]> stkentries;
    TreeSet<int[]> maxentries;
    int id;
    public MaxStack() {
        this.id = 0;
        Comparator<int[]> cmp = new Comparator<int[]>() {
            public int compare(int[] u, int[] v){
                if (u[0] != v[0])
                    return u[0] - v[0];
                else
                    return u[1] - v[1];
            }
        };
        stkentries = new TreeSet<>(cmp);
        maxentries = new TreeSet<>(cmp);
    }
    
    public void push(int x) {
        stkentries.add(new int[]{id, x});
        maxentries.add(new int[]{x, id});
        id += 1;
    }
    
    public int pop() {
        int[] top = stkentries.pollLast();
        maxentries.remove( new int[]{top[1], top[0]});
        return top[1];
    }
    
    public int top() {
        int[] cur = stkentries.getLast();
        return cur[1];
    }
    
    public int peekMax() {
        int[] cur = maxentries.getLast();
        return cur[0];
    }
    
    public int popMax() {
        int[] curmax = maxentries.pollLast();
        stkentries.remove( new int[]{curmax[1], curmax[0]});
        return curmax[0];
    }
}

/**
 * Your MaxStack object will be instantiated and called as such:
 * MaxStack obj = new MaxStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.peekMax();
 * int param_5 = obj.popMax();
 */