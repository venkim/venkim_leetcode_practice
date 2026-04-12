class Solution {
    private static final char ZERO = '0';
    private static final char ONEX = '1';
    public int longestBalanced(String s) {
        int n = s.length();
        int[] cnt = new int[2];
        int[] prefones = new int[1+n];
        for(int i = 0; i < n; i += 1){
            cnt[s.charAt(i) - '0'] += 1;
            prefones[i+1] = prefones[i] + (s.charAt(i) == ONEX ? 1 : 0);
        }

        int balance = 0, maxlen = 0;
        Map<Integer,List<Integer>> cnt2Idx = new HashMap<>();
        cnt2Idx.put(0, new ArrayList<>());
        cnt2Idx.get(0).add(-1);
        for(int i = 0; i < n; i++){
            char chq = s.charAt(i);
            // balance denotes equal number or a over cnt or under cnt
            // +s mean more 
            balance += (s.charAt(i) == ZERO ? -1 : 1);
            if (cnt2Idx.containsKey(balance)){
                for(int idx : cnt2Idx.get(balance)){
                    maxlen = Math.max(maxlen, i - idx);
                    break;
                }
            }
            cnt2Idx.putIfAbsent(balance, new ArrayList<>());
            cnt2Idx.get(balance).add(i);

            // one too many zero -- so if there is a 1 available exchange
            if (cnt2Idx.containsKey(balance - 2)){
                List<Integer> lst = cnt2Idx.get(balance-2);
                for(int idx: lst){
                    int oneinside = prefones[i+1] - prefones[idx+1];
                    int zeroinside = i - idx - oneinside;
                    if (zeroinside < cnt[0]){
                        maxlen = Math.max(maxlen, i - idx);
                        break;
                    }
                }
            }

            // one too many ONES - so if there is a zero available
            if (cnt2Idx.containsKey(balance + 2)){
                List<Integer> lst = cnt2Idx.get(balance + 2);
                for(int idx : lst){
                    int oneinside = prefones[i+1] - prefones[idx+1];
                    if (oneinside < cnt[1]){
                        maxlen = Math.max(maxlen, i - idx);
                        break;
                    }
                }
            }
        }
        return maxlen;
    }
}