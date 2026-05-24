class Solution {
    public List<List<Integer>> subsetsWithDup(int[] a) {
        int n = a.length;
        Arrays.sort(a);
        int numpwr = (1 << n);
        Set<String> seen = new HashSet<>();
        List<List<Integer>> rslt = new ArrayList<>();
        for(int i = 0; i < numpwr; i++){
            int mask = 1;
            List<Integer> curr = new ArrayList<>();
            StringBuilder sb = new StringBuilder();
            for(int j = 0; j < 10; j++){
                int jmask = mask << j;
                if ( (i & jmask) != 0){
                    curr.add( a[j] );
                    sb.append(a[j] + ",");
                }
            }
            if (seen.add(sb.toString())){
                rslt.add(new ArrayList<>(curr));
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna