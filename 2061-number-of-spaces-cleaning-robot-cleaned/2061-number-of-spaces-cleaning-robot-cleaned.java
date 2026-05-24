class Solution {
    int[][] dirs = {
        {0,1},{1,0},{0,-1},{-1,0}
    };
    int[][] room;
    int m, n;
    public int numberOfCleanRooms(int[][] room) {
        this.room = room;
        this.m = room.length;
        this.n = room[0].length;
 
        Queue<int[]> q = new LinkedList<int[]>();
        q.offer(new int[]{0,0,0});
        Set<String> vis = new HashSet<>();
        Set<String> cleaned = new HashSet<>();


        while (!q.isEmpty()){
            int[] cur = q.poll();
            String key = cur[0]+ "$" + cur[1] + "$" + cur[2];
            if (vis.contains(key)) continue;
            if (!isValid(cur[0], cur[1])) continue;
            vis.add(key);
            cleaned.add(cur[0] + "$" + cur[1]);

            int u = cur[0];
            int v = cur[1];
            int dirx = cur[2];
            
            int nx = u + dirs[dirx][0];
            int ny = v + dirs[dirx][1];
            if (!isValid(nx, ny)){
                if (!vis.contains(u + "$" + v + "$" + (1+dirx)%4))
                    q.offer(new int[]{u, v, (1+dirx) % 4});
            } else {
                if (!vis.contains(nx + "$" + ny + "$" + dirx))
                    q.offer(new int[]{nx, ny, dirx});
            }
        }
        return cleaned.size();
    }
    private boolean isValid(int u, int v){
        if (u < 0 || u >= m || v < 0 || v >= n) return false;
        if (room[u][v] == 1) return false;
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna