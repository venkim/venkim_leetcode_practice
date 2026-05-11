public class ZigzagIterator {

    Iterator<Integer> iterv1, iterv2;
    boolean v1turn = true;
    public ZigzagIterator(List<Integer> v1, List<Integer> v2) {
        this.iterv1 = v1.listIterator();
        this.iterv2 = v2.listIterator(); 
    }

    public int next() {
        int rtnval = 0;
        if (v1turn){
            v1turn = false;
            if (iterv1.hasNext()){
                return iterv1.next();
            } else {
                return iterv2.next();
            }
            
        } else {
            v1turn = true;
            if (iterv2.hasNext()){
                return iterv2.next();
            } else {
                return iterv1.next();
            }
        }
    }

    public boolean hasNext() {
        return iterv1.hasNext() || iterv2.hasNext();
        
    }
}

/**
 * Your ZigzagIterator object will be instantiated and called as such:
 * ZigzagIterator i = new ZigzagIterator(v1, v2);
 * while (i.hasNext()) v[f()] = i.next();
 */