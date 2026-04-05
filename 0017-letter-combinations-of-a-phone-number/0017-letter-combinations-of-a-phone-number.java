class Solution {
    Map<Character, String> digmap;
    public List<String> letterCombinations(String digits) {
        digmap = new HashMap<>();
        digmap.put('2', "abc");
        digmap.put('3', "def");
        digmap.put('4', "ghi");
        digmap.put('5', "jkl");
        digmap.put('6', "mno");
        digmap.put('7', "pqrs");
        digmap.put('8', "tuv");
        digmap.put('9', "wxyz");

        if (digits == null || digits.length() == 0){
            return new ArrayList<String>();
        }
        List<String> rslt = new ArrayList<>();
        helper(0, digits, new StringBuilder(), rslt);
        return rslt;
    }
    private void helper(int idx, String digits, StringBuilder sb, List<String> rslt){
        if (idx == digits.length()){
            rslt.add( sb.toString() );
            return;
        }
        char chq = digits.charAt(idx);
        String alpha = digmap.getOrDefault(chq, "#");
        for (int i = 0; i < alpha.length(); i++){
            sb.append(alpha.charAt(i));
            helper(idx + 1, digits, sb, rslt);
            sb.setLength(sb.length() - 1);
        }
    }
}