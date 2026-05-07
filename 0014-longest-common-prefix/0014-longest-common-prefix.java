class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null) return "";
        if (strs.length == 1) return strs[0];
        int minlen = strs[0].length(), n = strs.length;
        for(int i = 0; i < n; i++){
            minlen = Math.min(minlen, strs[i].length());
        }
        System.out.println("minlen = " + minlen);
        if (minlen == 0) return "";

        int lo = 0, hi = minlen, rslt = 0;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (possible(strs, mid)){
                rslt = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return strs[0].substring(0, rslt);
    }
    private boolean possible(String[] strs, int len){
        String pfx = strs[0].substring(0, len);
        for(int i = 1; i < strs.length; i++){
            if (!strs[i].startsWith(pfx))
                return false;
        }
        return true;
    }
}