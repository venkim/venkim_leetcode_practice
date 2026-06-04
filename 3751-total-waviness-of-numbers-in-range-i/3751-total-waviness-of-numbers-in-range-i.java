class Solution {
    public int totalWaviness(int num1, int num2) {
        int rslt = 0;
        for(int i = num1; i <= num2; i++){
            rslt += getWavy(i);
            System.out.println(" i " + i + " wavy = " + getWavy(i));
        }
        return rslt;
    }
    private int getWavy(int u){
        List<Integer> lst = new ArrayList<>();
        while (u > 0){
            int rem = u % 10;
            lst.add(0, rem);
            u = u/10;
        }
        if (lst.size() < 3) return 0;
        int n = lst.size(), rslt = 0;;
        for(int i = 1; i < lst.size() - 1; i++){
            int val = lst.get(i);
            int prev = lst.get(i - 1);
            int next = lst.get(i + 1);
            if (val > prev && val > next){
                rslt += 1;
            }
            if (val < prev && val < next){
                rslt += 1;
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna