class FizzBuzz {
    private int n;
    private int next = 1;
    private ReentrantLock lock;
    private Condition fizzReady, buzzReady, fizzbuzzReady, otherReady;

    public FizzBuzz(int n) {
        this.n = n;
        lock = new ReentrantLock();
        fizzReady = lock.newCondition();
        buzzReady = lock.newCondition();
        fizzbuzzReady = lock.newCondition();
        otherReady = lock.newCondition();
    }

    public void fizz(Runnable printFizz) throws InterruptedException {
        lock.lock();
        try {
            while (next <= n) {
                while (next <= n && !(next % 3 == 0 && next % 5 != 0)) {
                    fizzReady.await();
                }
                if (next > n) break;
                printFizz.run();
                advance();
            }
        } finally {
            lock.unlock();
        }
    }

    public void buzz(Runnable printBuzz) throws InterruptedException {
        lock.lock();
        try {
            while (next <= n) {
                while (next <= n && !(next % 5 == 0 && next % 3 != 0)) {
                    buzzReady.await();
                }
                if (next > n) break;
                printBuzz.run();
                advance();
            }
        } finally {
            lock.unlock();
        }
    }

    public void fizzbuzz(Runnable printFizzBuzz) throws InterruptedException {
        lock.lock();
        try {
            while (next <= n) {
                while (next <= n && !(next % 3 == 0 && next % 5 == 0)) {
                    fizzbuzzReady.await();
                }
                if (next > n) break;
                printFizzBuzz.run();
                advance();
            }
        } finally {
            lock.unlock();
        }
    }

    public void number(IntConsumer printNumber) throws InterruptedException {
        lock.lock();
        try {
            while (next <= n) {
                while (next <= n && (next % 3 == 0 || next % 5 == 0)) {
                    otherReady.await();
                }
                if (next > n) break;
                printNumber.accept(next);
                advance();
            }
        } finally {
            lock.unlock();
        }
    }

    // must be called while holding lock
    private void advance() {
        next++;
        if (next > n) {
            fizzReady.signalAll();
            buzzReady.signalAll();
            fizzbuzzReady.signalAll();
            otherReady.signalAll();
            return;
        }
        if (next % 3 == 0 && next % 5 == 0) fizzbuzzReady.signal();
        else if (next % 3 == 0) fizzReady.signal();
        else if (next % 5 == 0) buzzReady.signal();
        else otherReady.signal();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna