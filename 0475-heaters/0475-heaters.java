class Solution {
    int houselen, heaterlen;
    
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(houses);
        Arrays.sort(heaters);
        this.houselen = houses.length;
        this.heaterlen = heaters.length;
        int rslt = 0;

        int lo = 0, hi = Math.max(houses[houselen - 1], heaters[heaterlen - 1]);
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (isPossible(houses, heaters,mid)){
                rslt = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return rslt;
    }
    private boolean isPossible(int[] houses, int[] heaters, int rad){
        int i = 0, j = 0;
        while (i < houselen && j < heaterlen){
            if (houses[i] >= heaters[j] - rad &&
                houses[i] <= heaters[j] + rad){
                i += 1;
            } else if (houses[i] > heaters[j] + rad){
                j += 1;
            } else {
                return false;
            }
        }
        // if we covered all houses
        if (i == houselen)
            return true;
        return false;
    }
}