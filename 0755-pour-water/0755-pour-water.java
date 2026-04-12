class Solution {
    public int[] pourWater(int[] heights, int volume, int k) {
        int n = heights.length;
        int cur = 0;
        while (volume > 0){
            cur = k;
            while (cur > 0 && heights[cur-1] <= heights[cur]){
                cur -= 1;
            }
            // if not going left - go right
            while (cur < n-1 && heights[cur+1] <= heights[cur]){
                cur += 1;
            }
            // move left to k again ??
            while (cur > k && heights[cur] >= heights[cur-1]){
                cur -= 1;
            }
            heights[cur] += 1;
            volume -= 1;
        }
        return heights;
    }
}