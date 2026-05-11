class Solution {
    // BFS - with initial and stepping through without landing on deadends
    public int openLock(String[] deadends, String target) {
        Set<String> deadset = new HashSet<String>();
        for(String dd: deadends) deadset.add(dd);

        if (deadset.contains("0000")) return -1;

        Queue<String> q = new LinkedList<>();
        q.offer("0000");
        Set<String> seen = new HashSet<>();
        seen.add("0000");
        int nsteps = 0;
        while (!q.isEmpty()){
            int sz = q.size();
            while (sz-- > 0){
                String curr = q.poll();
                if (curr.equals(target)) return nsteps;
                char[] chary = curr.toCharArray();
                for(int i = 0;i < chary.length; i++){
                    char chq = chary[i];
                    char[] adjchqs = adjacent(chq);
                    for(char adjchar: adjchqs){
                        chary[i] = adjchar;
                        String adjstr = new String(chary);
                        if (deadset.contains(adjstr) || seen.contains(adjstr))
                            continue;
                        seen.add(adjstr);
                        q.offer(adjstr);
                    } 
                    chary[i] = chq;
                }

            }
            nsteps++;
        }
        return -1;
        
    }
    private char[] adjacent(char chq){
        char[] rslt = new char[2];
        int idx = chq - '0';

        int nidx = (idx + 1 + 10) % 10;
        rslt[0] = (char)(nidx + '0');

        int pidx = (idx - 1 + 10) % 10;
        rslt[1] = (char)(pidx + '0');
        return rslt;

    }
}