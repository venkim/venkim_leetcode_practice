// Java Iterator interface reference:
// https://docs.oracle.com/javase/8/docs/api/java/util/Iterator.html

class PeekingIterator implements Iterator<Integer> {
    Iterator<Integer> iterator;
    boolean peeked;
    Integer peekedValue;
	public PeekingIterator(Iterator<Integer> iterator) {
	    // initialize any member here.
	    this.iterator = iterator;
        this.peeked = false;
        this.peekedValue = null;
	}
	
    // Returns the next element in the iteration without advancing the iterator.
	public Integer peek() {
        if (peeked){
            return peekedValue;
        } else {
            peeked = true;
            peekedValue = iterator.next();
            return peekedValue;
        }
	}
	
	// hasNext() and next() should behave the same as in the Iterator interface.
	// Override them if needed.
	@Override
	public Integer next() {
        if (peeked){
            peeked = false;
            return peekedValue;
        } else {
            return iterator.next();
        }
	    
	}
	
	@Override
	public boolean hasNext() {
	    if (peeked) return true;
        return iterator.hasNext();
	}
}