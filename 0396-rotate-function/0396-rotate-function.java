class Solution {
    public int maxRotateFunction(int[] nums) {
        int fsum = 0;
        int n = nums.length;
        int sum = Arrays.stream(nums).sum();
        for(int i = 0; i < n; i++){
            fsum += i * nums[i];
        }
        int res = fsum;
        for(int i = 1; i < n; i++){
            fsum += n* nums[i-1] - sum;
            res = Math.max(res, fsum);
        }
        return res;
    }
}