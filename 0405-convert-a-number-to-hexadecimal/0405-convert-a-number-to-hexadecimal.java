class Solution {
    private static String alpha = "0123456789abcdef";
    public String toHex(int num) {
        StringBuilder sb = new StringBuilder();
        if (num == 0){
            return("0");
        }
        while (num != 0){
            int rem = (num & 0xf);
            // System.out.println(" rem is " + rem);
            sb.insert(0, alpha.charAt(rem));
            num = num >>> 4;
        }
        return sb.toString();
    }
}