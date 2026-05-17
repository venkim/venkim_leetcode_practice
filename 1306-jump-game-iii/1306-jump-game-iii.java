class Solution {
    public boolean canReach(int[] arr, int start) {
        int[] a = arr;
        int n = a.length;
        Set<Integer> seen = new HashSet<>();

        Queue<Integer> q = new LinkedList<>();
        q.offer(start);

        while (!q.isEmpty()){
            int sz = q.size();
            while (sz-- > 0){
                int curr = q.poll();
                if (arr[curr] == 0){
                    return true;
                }
               
                int jump = a[curr];
                if (curr + jump < n && !seen.contains(curr + jump)){
                    q.offer(curr + jump);
                    seen.add(curr + jump);
                }
                if (curr - jump >= 0 && !seen.contains(curr - jump)){
                    q.offer(curr - jump);
                    seen.add(curr - jump);
                }
            }
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna