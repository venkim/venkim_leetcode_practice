class Solution {
    public int[][] rotateGrid(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;

        int numlayer = Math.min(m, n) / 2;
        for(int layer = 0; layer < numlayer; layer++){
            List<Integer> rows = new ArrayList<>();
            List<Integer> cols = new ArrayList<>();
            List<Integer> vals = new ArrayList<>();
            // counter clockwise  
            // first column first
            for(int row = layer; row < m - 1 - layer; row += 1){
                rows.add(row);
                cols.add(layer);
                vals.add( grid[row][layer] );
            }
            // last row - m - 1 - layer , col = 
            for(int col = layer; col < n - 1 - layer; col += 1){
                rows.add( m - 1 - layer);
                cols.add( col );
                vals.add( grid[m-1-layer][col]);
            }
            // travers the last column in reverse
            for(int row = m - 1 - layer; row > layer ; row -= 1){
                rows.add( row );
                cols.add( n - 1 - layer);
                vals.add( grid[row][n-1-layer]);
            }
            // traverse the top row in reverse
            for(int col = n - 1 - layer; col > layer; col -= 1){
                rows.add( layer );
                cols.add( col );
                vals.add( grid[layer][col] );
            }
        

            int numelems = vals.size();
            int kmod = k % numelems;

            for(int i = 0; i < numelems; i++){
                int idx = (i - kmod + numelems) % numelems;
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
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna