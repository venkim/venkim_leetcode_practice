class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        Set<Integer> alist = new TreeSet<>();
        Set<Integer> blist = new TreeSet<>();

        int n = A.length;
        int[] rslt = new int[n];
        for(int i = 0; i < n; i++){
            alist.add( A[i] );
            blist.add( B[i] );
            rslt[i] = getCommon(alist, blist);
        }
        return rslt;
    }

    private int getCommon(Set<Integer> aset, Set<Integer> bset){
        int k = aset.size();
        Set<Integer> currset = new TreeSet<>(aset);
        currset.retainAll(bset);
        return currset.size();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna