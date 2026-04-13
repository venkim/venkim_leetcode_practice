class Solution {
    static class DUF {
        Map<String,String> dufMap;
        DUF(){
            dufMap = new HashMap<>();
        }
        
        public String find(String u){
            if (!dufMap.containsKey(u))
                dufMap.put(u,u);
            String rtn;
            while (!dufMap.get(u).equals(u))
                u = dufMap.get(u);
            return u;
        }
        public boolean connect(String u,String v){
            String paru = find(u);
            String parv = find(v);
            //System.out.println("Connect came in for u = " + u + "$ v = " + v);
            //System.out.println("par for u = " + paru + "$ parv = " + parv);
            if (paru.equals(parv)){
                //System.out.println("Already conn");
                return false;
            } else {
                //System.out.println("true - connecting..");
                dufMap.put(paru,parv);
                return true;
            }
        }
    }
    int m;
    int n;
    public boolean hasValidPath(int[][] grid) {
        this.m = grid.length;
        this.n = grid[0].length;
        
        DUF dufins = new DUF();
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if (grid[i][j] == 1){
                    int[] prev = new int[]{2*i,2*j-1};
                    int[] curr = new int[]{2*i, 2*j};
                    int[] next = new int[]{2*i, 2*j+1};
                    if (isValid(prev[0],prev[1])){
                        dufins.connect(prev[0] + "$" + prev[1] ,curr[0]+"$"+curr[1]);
                    }
                    if (isValid(next[0],next[1])){
                        dufins.connect(next[0]+"$" +next[1],curr[0]+"$"+curr[1]);
                    }
                } else if (grid[i][j] == 2){
                    int[] prev = new int[]{2*i-1,2*j};
                    int[] curr = new int[]{2*i,2*j};
                    int[] next = new int[]{2*i+1,2*j};
                    if (isValid(prev[0],prev[1])){
                        dufins.connect(prev[0] + "$" + prev[1] ,curr[0]+"$"+curr[1]);
                    }
                    if (isValid(next[0],next[1])){
                        dufins.connect(next[0]+"$" +next[1],curr[0]+"$"+curr[1]);
                    }
                } else if (grid[i][j] == 3){
                    int[] prev = new int[]{2*i,2*j-1};
                    int[] curr = new int[]{2*i,2*j};
                    int[] next = new int[]{2*i+1,2*j};
                    if (isValid(prev[0],prev[1])){
                         dufins.connect(prev[0] + "$" + prev[1] ,curr[0]+"$"+curr[1]);
                    }
                    if (isValid(next[0],next[1])){
                       dufins.connect(next[0]+"$" +next[1],curr[0]+"$"+curr[1]);
                    }
                } else if (grid[i][j] == 4){
                    int[] prev = new int[]{2*i,2*j+1};
                    int[] curr = new int[]{2*i,2*j};
                    int[] next = new int[]{2*i+1,2*j};
                    if (isValid(prev[0],prev[1])){
                        dufins.connect(prev[0] + "$" + prev[1] ,curr[0]+"$"+curr[1]);
                    }
                    if (isValid(next[0],next[1])){
                        dufins.connect(next[0]+"$" +next[1],curr[0]+"$"+curr[1]);
                    }
                } else if (grid[i][j] == 5){
                    int[] prev = new int[]{2*i,2*j-1};
                    int[] curr = new int[]{2*i,2*j};
                    int[] next = new int[]{2*i-1,2*j};
                    if (isValid(prev[0],prev[1])){
                         dufins.connect(prev[0] + "$" + prev[1] ,curr[0]+"$"+curr[1]);
                    }
                    if (isValid(next[0],next[1])){
                        dufins.connect(next[0]+"$" +next[1],curr[0]+"$"+curr[1]);
                    }
                } else if (grid[i][j] == 6){
                    int[] prev = new int[]{2*i-1,2*j};
                    int[] curr = new int[]{2*i,2*j};
                    int[] next = new int[]{2*i,2*j+1};
                    if (isValid(prev[0],prev[1])){
                        dufins.connect(prev[0] + "$" + prev[1] ,curr[0]+"$"+curr[1]);
                    }
                    if (isValid(next[0],next[1])){
                        dufins.connect(next[0]+"$" +next[1],curr[0]+"$"+curr[1]);
                    }
                } 
            }
        }
        
        System.out.println("find for 0 and 0 ##" + dufins.find(0+"$"+0));
        System.out.println("find m-1 and n-1 ##" + dufins.find(2*(m-1) + "$" + 2*(n-1)));
        if ( dufins.find(0+"$"+0).equals( dufins.find( 2*(m-1)+"$"+2*(n-1))) ){
            return true;
        }
        return false;
    }
    public boolean isValid(int u, int v){
        //System.out.println("Valid call comes in for u = " + u  + "v = " + v);
        if (u < 0 || v < 0 || u > 2*m || v > 2*n)
            return false;
        return true;
    }
    
}