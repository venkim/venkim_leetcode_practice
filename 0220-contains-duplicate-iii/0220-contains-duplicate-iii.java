class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] a, int indexDiff, int valueDiff) {
        TreeSet<Long> tset = new TreeSet<>();
        int n = a.length;
        for(int i = 0; i < n; i++){
            long elem = 1l * a[i];
            if (i > indexDiff){
                tset.remove( 1l * a[i - indexDiff - 1]);
            }
            Long floorval = tset.floor(elem);
            if (floorval != null && elem - floorval <= valueDiff){
                return true;
            }
            
            Long ceilxval = tset.ceiling(elem);
            if (ceilxval != null && ceilxval - elem <= valueDiff){
                return true;
            }
            tset.add( elem );
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna