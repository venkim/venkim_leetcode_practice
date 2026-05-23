class Solution {
    record Item(int val, int lft, int rgt){};
    public int[] maxValue(int[] a) {
        int n = a.length;
        List<Item> lst = new ArrayList<>();
        int[] rslt = new int[n];

        for(int i = 0; i < n; i++){
            int value = a[i];
            Item curr = new Item(value, i, i);
            while (!lst.isEmpty() && 
                    lst.getLast().val() > a[i]){
                Item top = lst.removeLast();
                curr = new Item(Math.max(curr.val, top.val()), 
                        top.lft(), curr.rgt());
            }

            lst.add(curr);
        }

        for(int i = 0; i < lst.size(); i++){
            Item curr = lst.get(i);
            for(int j = curr.lft(); j <= curr.rgt(); j++){
                rslt[j] = curr.val;
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna