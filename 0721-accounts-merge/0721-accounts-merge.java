class Solution {
    int[] id;
    int[] sz;
    String[] name;
    Map<String,Integer> emailmap;
    private int find(int u){
        while (u != id[u])
            u = id[u];
        return u;
    }
    private boolean connect(int u, int v){
        int paru = find(u);
        int parv = find(v);
        if (paru == parv)
            return false;
        if (sz[paru] > sz[parv]){
            sz[paru] += sz[parv];
            id[parv] = id[paru];
        } else {
            sz[parv] += sz[paru];
            id[paru] = id[parv];
        }
        return true;
    }
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        
        id = new int[n];
        sz = new int[n];
        name = new String[n];
        for(int i = 0; i < n; i++){
            id[i] = i;
            sz[i] = 1;
        }
        
        int idx = 0;
        emailmap = new HashMap<>();
        for(List<String> acct: accounts){
            String actname = acct.get(0);
            name[idx] = actname;
            
            for(int i = 1; i < acct.size(); i++){
                String temail = acct.get(i);
                if (emailmap.containsKey(temail)){
                    connect(idx, emailmap.get(temail));
                } else {
                    emailmap.put(acct.get(i), idx);
                }
            }
            idx++;
        }
        
        Map<Integer,TreeSet<String>> userEmails = new HashMap<>();
        for(int i = 0; i < n; i++){
            int paru = find(i);
            userEmails.putIfAbsent(paru, new TreeSet<>());
            List<String> curAcct = accounts.get(i);
            userEmails.get(paru).addAll(curAcct.subList(1,curAcct.size()));
        }
        
        List<List<String>> rslt = new ArrayList<>();
        for(Integer key: userEmails.keySet()){
            String tname = name[key];
            List<String> tt = new ArrayList<>();
            tt.add(tname);
            tt.addAll(userEmails.get(key));
            rslt.add(tt);
        }
        return rslt;
    }
}