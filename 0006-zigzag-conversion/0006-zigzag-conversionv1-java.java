class Solution {
    public String convert(String s, int nrows) {
        StringBuilder[] sbary = new StringBuilder[nrows];
        for(int row = 0; row < nrows; row += 1){
            sbary[row] = new StringBuilder();
        }

        int n = s.length(), idx = 0;
        while (true){
            for(int row = 0; row < nrows && idx < n; row += 1){
                char chq = s.charAt(idx++);
                sbary[row].append(chq);
            }

            for(int row = nrows - 2; row > 0 && idx < n; row -= 1){
                char chq = s.charAt(idx++);
                sbary[row].append(chq);
            }
            if (idx >= n) break;
        }
        StringBuilder sb = new StringBuilder();
        for(int row = 0; row < nrows; row += 1){
            sb.append(sbary[row]);
        }
        return sb.toString();
    }
}