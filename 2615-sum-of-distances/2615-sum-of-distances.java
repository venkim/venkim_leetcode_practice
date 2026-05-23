class Solution {
    public long[] distance(int[] a) {
        int n = a.length;
        long[] psum = new long[n];
        int[] cnt = new int[n];
        Map<Integer,Integer> posmap = new HashMap<>();

        for(int i = 0; i < n; i++){
            int elem = a[i];
            if (posmap.containsKey(elem)){
                int prev = posmap.get(elem);
                cnt[i] = cnt[prev] + 1;
                psum[i] = psum[prev] + (i - prev) * cnt[prev];
            } else {
                cnt[i] = 1;
            }
            posmap.put(elem, i);
        }

        posmap.clear();
        Arrays.fill(cnt, 0);
        long[] ssum = new long[n];
        for(int i = n-1; i >= 0; i--){
            int elem = a[i];
            if (posmap.containsKey(elem)){
                int next = posmap.get(elem);
                cnt[i] = cnt[next] + 1;
                ssum[i] = ssum[next] + (next - i) * cnt[next];
            } else {
                cnt[i] = 1;
            }
            posmap.put(elem, i);
        }
        
        long[] rslt = new long[n];
        for(int i = 0; i < n; i++){
            rslt[i] = psum[i] + ssum[i];
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna