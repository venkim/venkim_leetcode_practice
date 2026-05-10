class Solution {
    public int countPrimes(int n) {
        boolean[] composite = new boolean[n];
        Arrays.fill(composite, false);
        
        for(int i = 2; i <= (int)Math.sqrt(n); i++){
            if (composite[i])
                continue;
            
            for(int j = i*i; j < n; j += i){
                composite[j] = true;
            }
        }
        int rslt = 0;
        for(int i = 2; i < n; i++){
            if (!composite[i])
                rslt += 1;
        }
        return rslt;
    }
}