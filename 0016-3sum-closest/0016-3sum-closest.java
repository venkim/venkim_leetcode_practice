class Solution {
    public int threeSumClosest(int[] a, int target) {
        Arrays.sort(a);
        int rslt = a[0] + a[1] + a[2], n = a.length;
        for(int i = 0; i < n-2; i += 1){
            int fpart = a[i];
            int lo = i+1, hi = n-1;
            while (lo < hi){
                int spart = a[lo] + a[hi];
                int sum = fpart + spart;
                if (Math.abs(sum - target) < Math.abs(rslt - target)){
                    rslt = sum;
                }
                if (sum < target){
                    lo += 1;
                } else {
                    hi -= 1;
                }
            }
        }
        return rslt;
    }
}