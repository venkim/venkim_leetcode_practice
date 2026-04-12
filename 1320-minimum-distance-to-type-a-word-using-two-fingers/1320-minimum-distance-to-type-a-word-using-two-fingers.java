class Solution {
    public int minimumDistance(String word) {
        int n = word.length();
        int[][][] dp = new int[n][26][26];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < 26; j++){
                for(int k = 0; k < 26; k++){
                    dp[i][j][k] =Integer.MAX_VALUE;
                }
            }
        }

        // first letter either way
        for(int i = 0; i < 26; i++){
            dp[0][i][word.charAt(0) - 'A'] = 0;
            dp[0][word.charAt(0) - 'A'][i] = 0;
        }

        for(int i = 1; i < n; i++){
            int curr = word.charAt(i) - 'A';
            int prev = word.charAt(i-1) - 'A';
            int d = getDistance(prev, curr);

            for(int j = 0; j < 26; j++){
                dp[i][curr][j] = Math.min(dp[i][curr][j], dp[i-1][prev][j] + d);
                dp[i][j][curr] = Math.min(dp[i][j][curr], dp[i-1][j][prev] + d);

                if (prev == j){
                    for(int k = 0; k < 26; k++){
                        int d0 = getDistance(k, curr);
                        dp[i][curr][j] = Math.min(dp[i][curr][j], dp[i-1][k][j] + d0);
                        dp[i][j][curr] = Math.min(dp[i][j][curr], dp[i-1][j][k] + d0);
                    }
                }
            }
        }
        int rslt = Integer.MAX_VALUE;
        for(int i = 0; i < 26; i++){
            for(int j = 0;j < 26; j++){
                rslt = Math.min(rslt, dp[n-1][i][j]);
            }
        }
        return rslt;
        
    }

    private int getDistance(int u, int v){
        int x1 = u/6, y1 = u % 6;
        int x2 = v/6, y2 = v % 6;
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }
}