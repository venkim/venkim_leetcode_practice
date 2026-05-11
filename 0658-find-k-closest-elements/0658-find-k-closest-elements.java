class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int n = arr.length;
        if (k == n){
            List<Integer> lst = new ArrayList<>();
            for(int y: arr){
                lst.add(y);
            }
            return lst;
        }

        // let us try to find the starting position within the array
        int lo = 0, hi = n - k - 1, rslt = 0;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            // can mid be the starting point of the range
            int fdiff = x - arr[mid];
            // next range - diff
            int ndiff = arr[mid + k] - x;
            if (fdiff <= ndiff){
                hi = mid - 1;
            } else {
                lo = mid + 1;
                rslt = mid + 1;
            }
        }
        return Arrays.stream(arr, rslt, rslt + k).boxed().collect(Collectors.toList());
    }
}