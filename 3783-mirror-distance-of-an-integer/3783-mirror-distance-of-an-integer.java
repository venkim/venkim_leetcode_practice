class Solution {
    public int mirrorDistance(int n) {
        return Math.abs(n - reverse(n));
    }
    private int reverse(int u){
        int reval = 0;
        while (u > 0){
            int rem = u % 10;
            reval = 10 * reval + rem;
            u /= 10;
        }
        return reval;
    }
}