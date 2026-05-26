class Solution {
    public List<Integer> countSmaller(int[] a) {
        int n = a.length;
        int[][] idxpos = new int[n][2];
        for(int i = 0; i < n; i++){
            idxpos[i][0] = a[i];
            idxpos[i][1] = i;
        }
        Arrays.sort(idxpos, new Comparator<int[]>(){
            public int compare(int[] u, int[] v){
                return u[0] - v[0];
            }
        });

        Fenwick fenins = new Fenwick(n);
        Integer[] rslt = new Integer[n];
        // why does this work ?
        // at any given point of time query(n)
        // is the total of whatever you are keeping track of
        //   let us call that the first term
        // and query(idx) is all the elements smaller or equal to that idx
        //  let us call that second term
        //   that is why subtracting second term from first term
        // would give you all elements smaller to the right
        for(int i = 0; i < n; i++){
            fenins.update( idxpos[i][1] , 1);
            rslt[idxpos[i][1]] = ( fenins.query(n) - fenins.query(idxpos[i][1]));
            //System.out.println("i is " + i + " fenins n " + fenins.query(n) + " fen i 1 " + fenins.query(idxpos[i][1]));
        }
        return Arrays.asList(rslt);
    }
    static class Fenwick {
        int[] fenary;
        int n;
        public Fenwick(int sz){
            this.n = 1 + sz;
            this.fenary = new int[n + 1];
        }
        public int query(int idx){
            idx += 1;
            int rslt = 0;
            while (idx > 0){
                rslt += fenary[idx];
                idx -= (idx & (-idx));
            }
            return rslt;
        }
        public void update(int idx, int val){
            idx += 1;
            while (idx <= n){
                fenary[idx] += val;
                idx += (idx & (-idx));
            }
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna