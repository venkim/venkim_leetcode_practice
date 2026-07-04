class ZeroEvenOdd {
    private int n;
    Semaphore semzero, semoddx, semeven;
    
    public ZeroEvenOdd(int n) {
        this.n = n;
        this.semzero = new Semaphore(1);
        this.semoddx = new Semaphore(0);
        this.semeven = new Semaphore(0);
    }

    // printNumber.accept(x) outputs "x", where x is an integer.
    public void zero(IntConsumer printNumber) throws InterruptedException {
        for(int i = 1; i <= n; i++){
            semzero.acquire();
            printNumber.accept(0);
            if (i % 2 == 1){
                semoddx.release();
            } else {
                semeven.release();
            }
        }
    }

    public void even(IntConsumer printNumber) throws InterruptedException {
        for(int i = 2; i <= n; i += 2){
            semeven.acquire();
            printNumber.accept(i);
            semzero.release();
        }
    }

    public void odd(IntConsumer printNumber) throws InterruptedException {
        for(int i = 1; i <= n; i += 2){
            semoddx.acquire();
            printNumber.accept(i);
            semzero.release();
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna