class Solution {
    public long[] distance(int[] a) {
        int n = a.length;
        int[] cnt = new int[n];
        long[] psum = new long[n];

        Map<Integer,Integer> posmap = new HashMap<>();
        for(int i = 0; i < n; i++){
            int elem = a[i];
            if (posmap.containsKey(elem)){
                int prev = posmap.get(elem);
                psum[i] = psum[prev] + cnt[prev]*(i - prev);
                cnt[i] = cnt[prev] + 1;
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
                ssum[i] = ssum[next] + (next - i)*cnt[next];
                cnt[i] = cnt[next] + 1;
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