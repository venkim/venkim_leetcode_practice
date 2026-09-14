class Solution {
    public int[][] cyclicShift(int n, int[][] grid, int[] rowShift, int[] colShift) {
        
        for(int rshift = 0; rshift < rowShift.length; rshift++){
            int rowrot = rowShift[rshift];
            List<Integer> lst = new ArrayList<>();
            for(int col = 0; col < n; col++){
                lst.add( grid[rshift][col]);
            }
            for(int col = 0; col < n; col++){
                int idx = (col + rowrot + n) % n;
                grid[rshift][col] = lst.get(idx);
            }
        }

        for(int cshift = 0; cshift < colShift.length; cshift++){
            int colrot = colShift[cshift];
            List<Integer> lst = new ArrayList<>();
            for(int row = 0; row < n; row++){
                lst.add( grid[row][cshift] );
            }
            for(int row = 0; row < n; row++){
                int idx = (row + colrot + n) % n;
                grid[row][cshift] = lst.get(idx);
            }
        }
        return grid;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna