class FizzBuzz {
    private int n;
    private ReentrantLock lock;
    private Condition fizzReady, buzzReady;
    private Condition fizzbuzzReady, otherReady;
    private int curr;
    public FizzBuzz(int n) {
        this.n = n;
        this.curr = 1;
        this.lock = new ReentrantLock();
        this.fizzReady = lock.newCondition();
        this.buzzReady = lock.newCondition();
        this.fizzbuzzReady = lock.newCondition();
        this.otherReady = lock.newCondition();
    }

    // printFizz.run() outputs "fizz".
    public void fizz(Runnable printFizz) throws InterruptedException {
        lock.lock();
        try {
            while (curr <= n){
                while (curr <= n && !(curr % 3 == 0 && curr % 5 != 0)){
                    fizzReady.await();
                }
                if (curr > n) break;
                printFizz.run();
                advance();
            }
        } finally {
            lock.unlock();
        }
        
    }

    // printBuzz.run() outputs "buzz".
    public void buzz(Runnable printBuzz) throws InterruptedException {
        lock.lock();
        try {
            while (curr <= n){
                while (curr <= n && !(curr % 5 == 0 && curr % 3 != 0)){
                    buzzReady.await();
                }
                if (curr > n)
                    break;
                printBuzz.run();
                advance();
            }
        } finally {
            lock.unlock();
        }
    }

    // printFizzBuzz.run() outputs "fizzbuzz".
    public void fizzbuzz(Runnable printFizzBuzz) throws InterruptedException {  
        lock.lock();
        try {
        while (curr <= n){
            while (curr <= n && !(curr % 3 == 0 && curr % 5 == 0)){
                fizzbuzzReady.await();
            }
            if (curr > n) 
                break;
            printFizzBuzz.run();
            advance();
        }
        } finally {
            lock.unlock();
        }
    }

    // printNumber.accept(x) outputs "x", where x is an integer.
    public void number(IntConsumer printNumber) throws InterruptedException {
        lock.lock();
        try {
            while (curr <= n){
                while (curr <= n && !(curr % 3 != 0 && curr % 5 != 0)){
                    otherReady.await();
                }
                if (curr > n) break;
                printNumber.accept(curr);
                advance();
            }
        } finally {
            lock.unlock();
        }
    }
    private void advance() {
        curr++;
        if (curr > n){
            fizzReady.signalAll();
            buzzReady.signalAll();
            fizzbuzzReady.signalAll();
            otherReady.signalAll();
            return;
        }
        if (curr % 3 == 0 && curr % 5 == 0){
            fizzbuzzReady.signal();
        } else if (curr % 3 == 0){
            fizzReady.signal();
        } else if (curr % 5 == 0){
            buzzReady.signal();
        } else {
            otherReady.signal();
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna