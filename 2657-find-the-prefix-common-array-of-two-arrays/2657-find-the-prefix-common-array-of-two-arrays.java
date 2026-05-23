class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        Set<Integer> aset = new HashSet<>();
        Set<Integer> bset = new HashSet<>();
        int n = A.length;
        int[] rslt = new int[n];
        for(int i = 0; i < n; i++){
            aset.add(A[i]);
            bset.add(B[i]);
            rslt[i] = getCommon(aset, bset);
        }
        return rslt;
    }
    private int getCommon(Set<Integer> aset, Set<Integer> bset){
        Set<Integer> currset = new HashSet<>(aset);
        currset.retainAll(bset);
        return currset.size();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna