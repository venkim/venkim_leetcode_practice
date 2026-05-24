public class ZigzagIterator {
    Deque<ListIterator<Integer>> dq;

    public ZigzagIterator(List<Integer> v1, List<Integer> v2) {
        this.dq = new ArrayDeque<>();
        dq.offerLast(v1.listIterator());
        dq.offerLast(v2.listIterator());
    }

    public int next() {
        if (hasNext()){
            ListIterator<Integer> t = dq.pollFirst();
            int rtnval = t.next();
            dq.offerLast(t);
            return rtnval;
        }
        return -1;
    }

    public boolean hasNext() {
        // there could be two entries in the q
        if (dq.isEmpty()) return false;
        ListIterator<Integer> t = dq.peekFirst();
        if (t.hasNext()) return true;
        dq.pollFirst();
        if (dq.isEmpty()) return false;
        t = dq.peekFirst();
        if (t.hasNext()) return true;
        dq.pollFirst();
        return false;

    }
}

/**
 * Your ZigzagIterator object will be instantiated and called as such:
 * ZigzagIterator i = new ZigzagIterator(v1, v2);
 * while (i.hasNext()) v[f()] = i.next();
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna