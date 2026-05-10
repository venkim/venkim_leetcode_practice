class Solution {
    public int hIndex(int[] citations) {
        Arrays.sort(citations);
        int n = citations.length, rslt = 0;
        for(int i = n-1; i >= 0; i--){
            int numpaper = n - i;
            if (citations[i] >= numpaper){
                rslt = numpaper;
            } else {
                break;
            }
        } 
        return rslt;
    }
}