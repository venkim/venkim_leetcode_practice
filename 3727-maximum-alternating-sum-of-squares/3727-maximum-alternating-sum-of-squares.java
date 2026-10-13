class Solution {
    /*
    ** Idea is to sort the array
    ** in such a way - that squares of the integer are sorted in ascending order
    ** then sum the first half for min, second half for max
    ** and return the scdhalf square sum - fst half square sum
    */
    public long maxAlternatingSum(int[] nums) {
        Integer[] a = Arrays.stream(nums).boxed().toArray(Integer[]::new);
        Arrays.sort(a, new Comparator<Integer>(){
            public int compare(Integer u, Integer v){
                Long usq = 1l*u*u;
                Long vsq = 1l*v*v;
                return Long.compare(usq, vsq);
            }
        });

        int n = a.length;
        long fsthalfsum = 0;
        for(int i = 0; i < n/2; i++){
            fsthalfsum += 1l*a[i]*a[i];
        }

        long scdhalfsum = 0;
        for(int i = n/2; i < n; i++){
            scdhalfsum += 1l*a[i]*a[i];
        }
        return scdhalfsum - fsthalfsum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna