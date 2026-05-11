class Solution {
    public int maximumProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int max3 = Integer.MIN_VALUE;

        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;
        int min3 = Integer.MAX_VALUE;
        int n = nums.length;

        for(int i = 0; i < n; i++){
            int elem = nums[i];
            if (elem > max1){
                max3 = max2;
                max2 = max1;
                max1 = elem;
            } else if (elem > max2){
                max3 = max2;
                max2 = elem;
            } else if (elem > max3){
                max3 = elem;
            }
        }

       for(int i = 0; i < n; i++){
            int elem = nums[i];
            if (elem < min1){
                min3 = min2;
                min2 = min1;
                min1 = elem;
            } else if (elem < min2){
                min3 = min2;
                min2 = elem;
            } else if (elem < min3){
                min3 = elem;
            }
        }

        int rslt = max1 * max2 * max3;
        rslt = Math.max(rslt, min1*min2*max1);
        return rslt;
    }
}