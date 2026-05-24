/**
 * // This is the robot's control interface.
 * // You should not implement it, or speculate about its implementation
 * interface Robot {
 *     // Returns true if the cell in front is open and robot moves into the cell.
 *     // Returns false if the cell in front is blocked and robot stays in the current cell.
 *     public boolean move();
 *
 *     // Robot will stay in the same cell after calling turnLeft/turnRight.
 *     // Each turn will be 90 degrees.
 *     public void turnLeft();
 *     public void turnRight();
 *
 *     // Clean the current cell.
 *     public void clean();
 * }
 */

class Solution {
    private static final int[][] dirs = {
        {0,-1},{-1,0},{0,1},{1,0}
    };
    private static final String DELIM = "$";
    Set<String> vis;
    Robot robot;
    public void cleanRoom(Robot robot) {
        this.vis = new HashSet<>();
        this.robot = robot;
        dfs(0, 0, 0);
    }
    private void dfs(int u, int v, int d){
        robot.clean();
        vis.add(u + DELIM + v);

        for(int i = 0; i < dirs.length; i++){
            int effd = (d + i) % dirs.length;
            int nx = u + dirs[effd][0];
            int ny = v + dirs[effd][1];
            if (vis.add(nx + DELIM + ny) && robot.move() ){
                dfs(nx, ny, effd);
                goBack();
            }
            robot.turnRight();
        }
    }
    private void goBack(){
        robot.turnRight();
        robot.turnRight();
        robot.move();
        robot.turnRight();
        robot.turnRight();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna