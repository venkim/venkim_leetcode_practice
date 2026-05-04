class Solution {
    public boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();
        
        while (true){
            int sumsq = getSumSq(n);
            System.out.println("sumsq = " + sumsq);
            if (sumsq == 1){
                return true;
            }
            if (!seen.add(sumsq))
                return false;
            n = sumsq;
        }
        
    }
    private int getSumSq(int u){
        int val = 0;
        while (u > 0){
            int rem = u % 10;
            val = val + rem*rem;
            u = u / 10;
        }
        return val;
    }
}