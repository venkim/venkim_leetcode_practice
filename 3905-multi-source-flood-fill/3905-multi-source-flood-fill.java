class Solution {
    private int[][] dirs = {
        {-1,0},{0,1},{1,0},{0,-1}
    };
    int n, m;
    public int[][] colorGrid(int n, int m, int[][] sources) {
        this.n = n;
        this.m = m;
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            new Comparator<int[]>(){
                public int compare(int[] u, int[] v){
                    return v[2] - u[2];
                }
            }
        );

        Set<String> visited = new HashSet<>();
        int[][] rslt = new int[n][m];
        for(int i = 0 ; i < sources.length; i++){
            int x = sources[i][0];
            int y = sources[i][1];
            int color = sources[i][2];
            rslt[x][y] = color;

            pq.offer(new int[]{x,y,color});
            visited.add(x + "$" + y);
        }

        // Set<String> visited = new HashSet<>();
        List<int[]> lst = new ArrayList<>();

        while (!pq.isEmpty()){
            
            PriorityQueue<int[]> t = new PriorityQueue<>(
                new Comparator<int[]>(){
                    public int compare(int[] u, int[] v){
                        return v[2] - u[2];
                    }
                }
            );
            int sz = pq.size();
            while (sz-- > 0){
                int[] curr = pq.poll();

                int x = curr[0];
                int y = curr[1];
                int color = curr[2];

                for(int[] dir: dirs){
                    int nx = x + dir[0];
                    int ny = y + dir[1];
                    if (!isValid(nx, ny))
                        continue;
                    if (!visited.add(nx + "$" + ny))
                        continue;
                    lst.add(new int[]{nx, ny, color});
                    t.offer(new int[]{nx, ny, color});
                }
            }
            pq = t;
        }

        for(int i = 0; i < lst.size(); i++){
            int x = lst.get(i)[0];
            int y = lst.get(i)[1];
            int color = lst.get(i)[2];
            if (rslt[x][y] == 0)
                rslt[x][y] = color;
        }
        return rslt;
    }
    private boolean isValid(int u, int v){
        if (u < 0 || u >= n || v < 0 || v >= m)
            return false;
        return true;
    }
}