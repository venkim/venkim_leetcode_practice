class Solution {
    public boolean checkDivisibility(int n) {
        List<Integer> digs = getDigits(n);
        int digsum = getSum(digs);
        int digprd = getPrd(digs);
        System.out.println("digsum = " + digsum + " digprd = " + digprd);
        if (n % (digsum + digprd) == 0) 
            return true;
        return false;
    }
    private int getSum(List<Integer> u){
        int sum = 0;
        for(int i = 0; i < u.size(); i++){
            sum += u.get(i);
        }
        return sum;
    }
    private int getPrd(List<Integer> u){
        int prd = 1;
        for(int i = 0; i < u.size(); i++){
            prd *= u.get(i);
        }
        return prd;
    }
    private List<Integer> getDigits(int u){
        List<Integer> lst = new ArrayList<>();
        while (u > 0){
            lst.add( u % 10);
            u = u/10;
        }
        return lst;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna