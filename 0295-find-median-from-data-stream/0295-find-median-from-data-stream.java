class MedianFinder {


    PriorityQueue<Integer> loside, hiside;
    public MedianFinder() {
        loside = new PriorityQueue<>(Comparator.reverseOrder());
        hiside = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        loside.add(num);
    }
    
    public double findMedian() {
        rebalance();
        int losize = loside.size();
        int hisize = hiside.size();
        if (losize > hisize){
            return loside.peek();
        } else if (hisize > losize){
            return hiside.peek();
        } else {
            int a = loside.peek();
            int b = hiside.peek();
            return 1.0 * (a+b)/2.0;
        }
    }
    private void rebalance(){
        while (loside.size() > hiside.size()){
            hiside.offer( loside.poll() );
        }
        while (hiside.size() > loside.size()){
            loside.offer(hiside.poll());
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */