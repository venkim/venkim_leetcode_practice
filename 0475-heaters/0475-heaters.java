class Solution {
    int houselen, heaterlen;
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(heaters);
        Arrays.sort(houses);
        this.houselen = houses.length;
        this.heaterlen = heaters.length;
        int radius = 0;

        int lo = 0, hi = Math.max(houses[houselen - 1],heaters[heaterlen - 1]);
        int rslt = hi;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (isPossible(houses, heaters, mid)){
                rslt = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return rslt;
    }
    private boolean isPossible(int[] houses, int[] heaters, int currad){
        int i = 0, j = 0;
        while (i < houselen && j < heaterlen){
            if (heaters[j] - currad <= houses[i] && 
                heaters[j] + currad >= houses[i]){
                    // houses i is fully covered by j heater
                i += 1;
            } else if (heaters[j] + currad < houses[i]){
                j += 1;
            } else {
                return false;
            }
        }
        if (i == houselen){
            return true;
        }
        return false;
    }
}