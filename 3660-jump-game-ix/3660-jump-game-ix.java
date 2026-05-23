class Solution {
    record Item(int value, int lft, int rgt){}
    public int[] maxValue(int[] a) {
        int n = a.length;
        int[] rslt = new int[n];

        List<Item> stk = new ArrayList<>();
        for(int i = 0; i < n; i++){
            Item curr = new Item(a[i], i , i);

            while (!stk.isEmpty() && 
                    stk.getLast().value() > a[i]){
                Item top = stk.removeLast();
                curr = new Item(
                    Math.max(curr.value(), top.value()),
                    top.lft(),
                    curr.rgt()
                );
            }
            stk.add(curr);
        }

        for(int i = 0; i < stk.size(); i++){
            for(int j = stk.get(i).lft(); j <= stk.get(i).rgt(); j++){
                rslt[j] = stk.get(i).value();
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna