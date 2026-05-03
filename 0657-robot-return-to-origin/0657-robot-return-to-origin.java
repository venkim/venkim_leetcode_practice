class Solution {
    public boolean judgeCircle(String moves) {
        int cntlft = 0;
        int cntup = 0;
        for(char chq: moves.toCharArray()){
            if (chq == 'L'){
                cntlft += 1;
            } else if (chq == 'R'){
                cntlft -= 1;
            } else if (chq == 'U'){
                cntup += 1;
            } else {
                cntup -= 1;
            }
        }
        
        if (cntlft == 0 && cntup == 0){
            return true;
        }
        return false;
    }
}