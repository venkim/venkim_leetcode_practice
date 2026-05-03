class Solution {
    public int removeDuplicates(int[] a) {
        int n = a.length;
        int fast = 1, slow = 1;
        for(fast = 1; fast < n; fast += 1){
            if (a[fast] != a[fast-1]){
                a[slow] = a[fast];
                slow += 1;
            }
        }
        return slow;
    }
}