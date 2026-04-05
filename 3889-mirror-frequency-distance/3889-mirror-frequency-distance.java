class Solution {
    public int mirrorFrequency(String s) {
        Set<Character> counted = new HashSet<Character>();
        Map<Character,Integer> cmap = new HashMap<>();
        System.out.println("s length is " + s.length());
        for(char chq: s.toCharArray()){
            cmap.put(chq, 1 + cmap.getOrDefault(chq, 0));
            
        }

        int rslt = 0;
        for(char chq: s.toCharArray()){
            int ofreq = cmap.get(chq).intValue();

            char mchq = getMirror(chq);

            int mfreq = cmap.getOrDefault(mchq, 0).intValue();

            if (counted.contains(chq) || counted.contains(mchq))
                continue;
            // System.out.println("chq = " + chq + " mchq = " + mchq);
            // System.out.println("ofreq = " + ofreq + " mfreq = " + mfreq);
            
            int diff = Math.abs(ofreq - mfreq);
            rslt += diff;
            counted.add(chq);
            counted.add(mchq);
        }
        return rslt;
    }
    private char getMirror(char chq){
        if (Character.isLetter(chq)){
            return (char)('a' + ('z' - chq));
        }
        if (Character.isDigit(chq)){
            return (char)( ('9' - chq) + '0');
        }
        return 'a';
    }
}