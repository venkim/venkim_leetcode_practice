class Solution {
    private int[] dateOfMonths = {
        31,28,31,30,31,30,31,31,30,31,30,31
    };
    int[] pfxsum;

    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
       pfxsum = new int[13];
       for(int i = 0; i < 12; i++){
        pfxsum[i+1] = pfxsum[i] + dateOfMonths[i];
       }
       int arriveAliceDay = calcDayOfYear(arriveAlice);
       int leaveAliceDay = calcDayOfYear(leaveAlice);
       int arriveBobDay = calcDayOfYear(arriveBob);
       int leaveBobDay = calcDayOfYear(leaveBob);

       int maxArrive = Math.max(arriveAliceDay, arriveBobDay);
       int minLeave = Math.min(leaveAliceDay, leaveBobDay);
       if (maxArrive > minLeave) return 0;
       return minLeave - maxArrive + 1;
           
    }
    private int calcDayOfYear(String day){
        int month = Integer.parseInt(day.substring(0,2));
        int date = Integer.parseInt(day.substring(3));
        return pfxsum[month - 1] + date;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna