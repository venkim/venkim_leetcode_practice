class Solution {
    public String largestNumber(int[] nums) {
        int n = nums.length;
        Integer[] a = new Integer[n];
        for(int i = 0; i < n; i++){
            a[i] = nums[i];
        }
        Arrays.sort(a, new Comparator<Integer>(){
            public int compare(Integer u, Integer v){
                String ustr = String.valueOf(u);
                String vstr = String.valueOf(v);
                String uvstr = ustr + vstr;
                String vustr = vstr + ustr;
                if (uvstr.compareTo(vustr) < 0){
                    return 1;
                } else {
                    return -1;
                }
            }
        });
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++){
            sb.append(String.valueOf(a[i]));
        }
        while (sb.charAt(0) == '0' && sb.length() > 1){
                sb.deleteCharAt(0);
        }
        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna