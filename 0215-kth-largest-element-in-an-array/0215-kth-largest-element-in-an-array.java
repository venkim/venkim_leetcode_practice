class Solution {
    public int findKthLargest(int[] a, int k) {
        int n = a.length;
        int lft = 0, rgt = n-1;
        while (true){
            int pvt = partition(a, lft, rgt);
            if (pvt == n - k){
                // found the element
                return a[pvt];
            } else if (pvt < n - k){
                lft = pvt + 1;
            } else {
                rgt = pvt - 1;
            }
        }

    }
    private int partition(int[] a, int lft, int rgt){
        int pivot = lft + (rgt - lft)/2;
        int pvtelem = a[pivot];
        int slow = lft, fast = lft;
        // put the pivot element to rgt
        swap(a, pivot, rgt);
        while (fast < rgt){
            if (a[fast] < pvtelem){
                swap(a,fast, slow);
                slow += 1;
            }
            fast += 1;
        }
        swap(a, slow, rgt);
        return slow;
    }
    private void swap(int[] a, int u, int v){
        int t = a[u];
        a[u] = a[v];
        a[v] = t;
    }

}