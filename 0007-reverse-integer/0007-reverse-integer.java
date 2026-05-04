class Solution {
    public int reverse(int x) {
        int val = 0;
        boolean sign = true;
        if (x < 0){
            sign = false;
            x = -x;
        }
        if (x == 0) return 0;
        while (x > 0){
            int rem = x % 10;
            if (val > Integer.MAX_VALUE/10){
                return 0;
            }
            val = val*10 + rem;
            x = x/10;
        }
        return val * (sign == false ? -1 : 1);
    }
}