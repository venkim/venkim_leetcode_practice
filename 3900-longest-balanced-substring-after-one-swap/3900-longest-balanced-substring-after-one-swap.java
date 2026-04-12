class Solution {
    public int longestBalanced(String s) {
        int n = s.length();
        Map<Integer,List<Integer>> mp = new HashMap<>();
        mp.put(0, new ArrayList<>());
        mp.get(0).add( -1 );

        int mx = 0, cnt = 0, cnt0 = 0, cnt1 = 0;
        int[] pref = new int[1+n];
        for(int i = 1; i <= n; i++){
            pref[i] = pref[i-1] + (s.charAt(i-1) == '1' ? 1 : 0);
            if (s.charAt(i-1) == '1') 
                cnt1 += 1;
            else
                cnt0 += 1;
        }

        for(int i = 0; i < n; i++){
            char chq = s.charAt(i);
            if (chq == '1'){
                cnt += 1;
            } else {
                cnt -= 1;
            }
            if (mp.containsKey(cnt)){
                for(int idx : mp.get(cnt)){
                    mx = Math.max(mx, i - idx);
                    break;
                }
            }
            mp.putIfAbsent(cnt, new ArrayList<>());
            mp.get(cnt).add(i);

            if (mp.containsKey(cnt-2)){
                List<Integer> lst = mp.get(cnt-2);
                for(int idx : lst){
                    int one = pref[i+1] - pref[idx + 1];
                    int zero = (i - idx - one);
                    if (zero < cnt0){
                        mx = Math.max(mx, i - idx);
                        break;
                    }
                }
            }

            if (mp.containsKey(cnt + 2)){
                for(int idx : mp.get(cnt+2)){
                    int one = pref[i+1] - pref[idx+1];
                    if (one < cnt1){
                        mx = Math.max(mx, i - idx);
                        break;
                    }
                }
            }
        }
        return mx;
    }
}