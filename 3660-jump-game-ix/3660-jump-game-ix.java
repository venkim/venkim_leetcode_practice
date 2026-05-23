class Solution {
    record Item(int value, int lft, int rgt){};
    int n;
    public int[] maxValue(int[] a) {
        this.n = a.length;

        List<Item> lst = new ArrayList<>();
        for(int i = 0; i < n; i++){
            Item curr = new Item(a[i], i , i);

            while (!lst.isEmpty() && lst.getLast().value() > a[i]){
                Item top = lst.removeLast();
                curr = new Item( Math.max(top.value(), curr.value()), 
                            top.lft(), curr.rgt() );

            }
            lst.add(curr);
        }

        int[] rslt = new int[n];
        for(int i = 0; i < lst.size(); i++){
            for(int j = lst.get(i).lft(); j <= lst.get(i).rgt(); j += 1){
                rslt[j] = lst.get(i).value();
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna