class Solution {
    public int findKthLargest(int[] a, int k) {
        int n = a.length;
        int lft = 0, rgt = n - 1;
        while (true){
            int pvt = partition(a, lft, rgt);
            if (pvt == n - k){
                return a[pvt];
            } else if (pvt < n - k){
                lft = 1 + pvt; 
            } else {
                rgt = pvt - 1;
            }
        }
    }
    private int partition(int[] a, int lft, int rgt){
        
        int rnd = lft + (int)( (rgt - lft) * Math.random() );
        int pvtelem = a[rnd];
        int slow = lft, fast = lft;
        swap(a, rnd, rgt);
        while (fast < rgt){
            if (a[fast] < pvtelem){
               swap(a, slow, fast);
               slow += 1; 
            }
            fast += 1;
        }
        swap(a, slow, fast);
        return slow;
    }
    private void swap(int[] a, int u, int v){
        int t = a[u];
        a[u] = a[v];
        a[v] = t;
    }
}