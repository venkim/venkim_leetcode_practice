class Robot {
    private static final int[][] dirs = {
        {1,0},{0,1},{-1,0},{0,-1}
    };
    private static final String[] descDirections= {
        "East", "North", "West", "South"
    };

    int width, height;
    int curdir = 0;
    int[] pos;
    public Robot(int width, int height) {
        this.width = width;
        this.height = height;
        this.pos = new int[]{0,0};
    }
    
    public void step(int num) {
        num = num % (2*width + 2*height - 4);
        while (num > 0){
            if (!isNextValid()){
                getNextPos();
            } else {
                this.pos[0] += dirs[curdir][0];
                this.pos[1] += dirs[curdir][1];
            }
            num -= 1;
        }
    }
    private boolean isNextValid(){
        int x = pos[0] + dirs[curdir][0];
        int y = pos[1] + dirs[curdir][1];

        if (x < 0 || x >= width ||
            y < 0 || y >= height)
            return false;
        return true;
    }

    private void getNextPos(){
        curdir = (curdir + 1) % 4;
        pos[0] += dirs[curdir][0];
        pos[1] += dirs[curdir][1];
    }

    
    public int[] getPos() {
        return pos;
    }
    
    public String getDir() {
        return descDirections[curdir];
    }
}

/**
 * Your Robot object will be instantiated and called as such:
 * Robot obj = new Robot(width, height);
 * obj.step(num);
 * int[] param_2 = obj.getPos();
 * String param_3 = obj.getDir();
 */