class Solution {
    public int[][] rotateGrid(int[][] grid, int k) {
        int m = grid.length, n = grid[0].length;
        int maxlayer = Math.min(m/2,n/2);
        for(int layer = 0; layer < maxlayer; layer++){
            List<Integer> rows = new ArrayList<>();
            List<Integer> cols = new ArrayList<>();
            List<Integer> vals = new ArrayList<>();

            for(int i = layer ; i < m - 1 - layer; i++){
                rows.add(i);
                cols.add(layer);
                vals.add( grid[i][layer] );
            }            

            for(int j = layer ; j < n - 1 - layer; j++){
                rows.add(m - 1 - layer);
                cols.add( j );
                vals.add( grid[m-1-layer][j]);
            }

            for(int i = m - 1- layer; i > layer; i--){
                rows.add(i);
                cols.add(n - 1- layer);
                vals.add( grid[i][n-1-layer]);
            }

            for(int j = n - 1 - layer; j > layer; j--){
                rows.add(layer);
                cols.add(j);
                vals.add( grid[layer][j] );
            }

            int totsize = vals.size();
            int kk = k % totsize;
            System.out.println("k is = " + k + " kk = " + kk);
            System.out.println("totsize = " + totsize);
            System.out.println("rows size " + rows.size() + " colsize = " + cols.size());
            for(int i = 0; i < totsize; i++){
                int idx = (i - kk + totsize) % totsize;
                int row = rows.get(i);
                int col = cols.get(i);
                grid[row][col] = vals.get(idx);
            }
        }
        return grid;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna