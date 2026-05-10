class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] frq = new int[1+n];
        // normalize the frequency for countin sort
        // any counts over n - gets slashed to n
        for(int i = 0; i < n; i++){
            int cits = citations[i];
            if (cits <= n){
                frq[cits] += 1;
            } else {
                frq[n] += 1;
            }
        } 

        int sumpapers = 0;
        for(int i = n; i >= 0; i--){
            sumpapers += frq[i];
            if (sumpapers >= i)
                return i;
        }
        return 0;
        
    }
}