class Solution {
    public int countSpecialIntegers(int[] a) {
        Map<Integer, List<Integer>> presmap = new HashMap<>();
        int n = a.length;
        for(int i = 0; i < n; i++){
            presmap.putIfAbsent(a[i], new ArrayList<>());
            presmap.get(a[i]).add(i);
        }

        int cnt = 0;
        for(Map.Entry<Integer,List<Integer>> ent: presmap.entrySet()){
            List<Integer> lst = ent.getValue();
            if (lst.size() == 1){
                cnt += 1;
            } else {
                boolean allcontig = true;
                int curr = lst.get(0);
                for(int i = 1; i < lst.size(); i++){
                    if (curr + 1 != lst.get(i)){
                        allcontig = false;
                        break;
                    }
                    curr += 1;
                }
                if (allcontig){
                    cnt += 1;
                }
            }
        }
        return cnt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna