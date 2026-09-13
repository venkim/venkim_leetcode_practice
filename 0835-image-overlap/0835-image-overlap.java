class Solution {
    public int largestOverlap(int[][] img1, int[][] img2) {
        List<int[]> repr1 = getRepr(img1);
        List<int[]> repr2 = getRepr(img2);

        int maxoverlaps = 0;
        Map<String, Integer> groupCount = new HashMap<>();
        for(int[] ent1: repr1){
            for(int[] ent2: repr2){
                int xdiff = ent1[0] - ent2[0];
                int ydiff = ent1[1] - ent2[1];
                String key = xdiff + "$" + ydiff;

                groupCount.put(key, 1 + groupCount.getOrDefault(key, 0));
                maxoverlaps = Math.max(maxoverlaps, groupCount.get(key));
            }
        }
        return maxoverlaps;
    }
    private List<int[]> getRepr(int[][] img){
        List<int[]> lst = new ArrayList<>();
        int row = img.length, col = img[0].length;
        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                if (img[i][j] == 1){
                    lst.add(new int[]{i, j});
                }
            }
        }
        return lst;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna