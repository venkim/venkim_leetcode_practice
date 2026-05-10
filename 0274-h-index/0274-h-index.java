class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] frq = new int[1+n];
        for(int i = 0; i < n; i++){
            int cits = citations[i];
            if (cits > n){
                frq[n] += 1;
            } else {
                frq[cits] += 1;
            }
        }
        int sum = 0;
        for(int i = n; i >= 0; i--){
            sum += frq[i];
            if (sum >= i) return i;
        }
        return 0;
    }
}