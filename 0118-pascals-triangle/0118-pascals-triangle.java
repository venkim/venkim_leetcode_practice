class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> rslt = new ArrayList<>();

        List<Integer> curr = new ArrayList<>();
        curr.add(1);
        rslt.add(curr);
        if (numRows == 1) return rslt;
        for(int i = 1; i < numRows; i++){
            List<Integer> prev = rslt.get(i-1);

            curr = new ArrayList<>();
            curr.add(1);
            for(int j = 1; j < prev.size(); j++){
                curr.add(prev.get(j) + prev.get(j-1));
            }
            curr.add(1);
            rslt.add( curr );
        }
        return rslt;
    }
}