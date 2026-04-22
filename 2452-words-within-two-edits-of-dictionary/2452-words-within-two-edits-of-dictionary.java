class Solution {
    static class Node {
        boolean status;
        String word;
        public Node(boolean stat, String wd){
            this.status = stat;
            this.word = wd;
        }
    }
    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        List<String> rslt = new ArrayList<>();
        int qlen = queries.length;
        for(int i = 0; i < qlen; i++){
            String qryword = queries[i];
            Node curr = isPossible(qryword, dictionary);
            if (curr.status){
                rslt.add(qryword);
            }
        }
        return rslt;
    }
    private Node isPossible(String qryword, String[] dict){
        for(String wd: dict){
            if (isMatch(qryword, wd))
                return new Node(true, wd);
        }
        return new Node(false, "");
    }
    private boolean isMatch(String qry, String wd){
        int miss = Math.abs(qry.length() - wd.length());
        for(int i = 0; i < Math.min(wd.length(), qry.length()); i += 1){
            if (qry.charAt(i) != wd.charAt(i)){
                miss += 1;
            }
        }
        if (miss > 2) return false;
        return true;
    }
}