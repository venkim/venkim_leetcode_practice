class SparseVector {
    List<int[]> lst;
    // Advantage is that if only 10 entries of 1000 entries
    // have any data, we save 90% space. though we store
    // the index along with the entry instead of storing 1000
    // out of which most of it is zero, we only store 20 elemtnts
    // for 10 entries. still a substrantial savings.
    SparseVector(int[] nums) {
        this.lst = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
            lst.add(new int[]{i, nums[i]});
        }
    }
    
	// Return the dotProduct of two sparse vectors
    public int dotProduct(SparseVector vec) {
        int cursz = this.lst.size();
        int othsz = vec.lst.size();
        int rslt = 0;
        if (cursz < othsz){
            for(int[] entry: this.lst){
                int idx = entry[0];
                int val = entry[1];

                int otherval = vec.getValue(idx);
                rslt += val * otherval;
            }
        } else {
            for(int[] entry: vec.lst){
                int othidx = entry[0];
                int othval = entry[1];

                int val = this.getValue(othidx);
                rslt += othval * val;
            }
        }
        return rslt;
    }
        
    // this method is useful to get the value 
    // given an index. Often used by multiplication with other
    // when that instance needs to get a value by index
    public int getValue(int idx){
        int lo = 0, hi = lst.size();
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            int[] curr = this.lst.get(mid);
            int curridx = curr[0];
            int currval = curr[1];
            if (curridx == idx){
                return currval;
            } else if (curridx < idx){
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return 0;
    }

}

// Your SparseVector object will be instantiated and called as such:
// SparseVector v1 = new SparseVector(nums1);
// SparseVector v2 = new SparseVector(nums2);
// int ans = v1.dotProduct(v2);

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna