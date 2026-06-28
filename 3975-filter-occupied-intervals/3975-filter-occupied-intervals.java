class Solution {
    public List<List<Integer>> filterOccupiedIntervals(int[][] occupiedIntervals, int freeStart, int freeEnd) {
        List<int[]> occupied = merge(occupiedIntervals);
        List<List<Integer>> rslt = remove(occupied, freeStart, freeEnd);
        return rslt;
    }

    private List<List<Integer>> remove(List<int[]> lst, int fsta, int fend) {
        List<List<Integer>> rslt = new ArrayList<>();
        for (int[] curr : lst) {
            int cursta = curr[0];
            int curend = curr[1];

            // No overlap with free interval — keep entirely
            if (fend < cursta || fsta > curend) {
                rslt.add(Arrays.asList(cursta, curend));
            }
            // Free interval completely covers occupied — drop entirely
            else if (fsta <= cursta && fend >= curend) {
                // nothing to add
            }
            // Free interval splits the occupied interval
            else if (fsta > cursta && fend < curend) {
                rslt.add(Arrays.asList(cursta, fsta - 1));
                rslt.add(Arrays.asList(fend + 1, curend));
            }
            // Free interval overlaps left portion — keep right part
            else if (fsta <= cursta && fend < curend) {
                rslt.add(Arrays.asList(fend + 1, curend));
            }
            // Free interval overlaps right portion — keep left part
            else if (fsta > cursta && fend >= curend) {
                rslt.add(Arrays.asList(cursta, fsta - 1));
            }
        }
        return rslt;
    }

    private List<int[]> merge(int[][] intervals) {
        Arrays.sort(intervals, (u, v) -> u[0] - v[0]);
        List<int[]> rslt = new ArrayList<>();
        int[] prev = intervals[0];
        for (int i = 1; i < intervals.length; i++) {
            if (isOverlap(prev, intervals[i])) {
                prev[1] = Math.max(prev[1], intervals[i][1]);
            } else {
                rslt.add(new int[]{prev[0], prev[1]});
                prev = new int[]{intervals[i][0], intervals[i][1]};
            }
        }
        rslt.add(new int[]{prev[0], prev[1]}); // don't forget last interval
        return rslt;
    }

    private boolean isOverlap(int[] u, int[] v) {
        return Math.max(u[0], v[0]) <= Math.min(u[1], v[1]) + 1; // +1 handles touching
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna