class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> rslt = new ArrayList<>();
        if (nums == null || nums.length == 0)
            return rslt;
        int cand1 = nums[0], cand2 = nums[0];
        int cnt1 = 0, cnt2 = 0;;
        for(int x : nums){
            if (x == cand1){
                cnt1++;
            } else if (x == cand2){
                cnt2++;
            } else if (cnt1 == 0){
                cand1 = x;
                cnt1++;
            } else if (cnt2 == 0){
                cand2 = x;
                cnt2++;
            } else {
                cnt1--;
                cnt2--;
            }
        }
        System.out.println("cand1 and 2" + cand1 + " $ " + cand2);
        System.out.println("cnt1 and 2 " + cnt1 + " $ " + cnt2);
        
        // reset cnt1 and 2
        cnt1 = cnt2 = 0;
        for(int i = 0; i < nums.length; i++){
            if (nums[i] == cand1)
                cnt1++;
            else if (nums[i] == cand2)
                cnt2++;
        }
        System.out.println("cand1 and 2" + cand1 + " $ " + cand2);
        System.out.println("cnt1 and 2 " + cnt1 + " $ " + cnt2);
        int lim = nums.length / 3;
        if (cnt1 > lim)
            rslt.add(cand1);
        if (cnt2 > lim)
            rslt.add(cand2);
        return rslt;
    }
}