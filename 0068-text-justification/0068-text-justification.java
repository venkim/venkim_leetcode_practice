class Solution {
    String[] words;
    int maxWidth, n;
    public List<String> fullJustify(String[] words, int maxWidth) {
        this.words = words;
        this.maxWidth = maxWidth;
        this.n = words.length;

        List<String> rslt = new ArrayList<>();
        int lft = 0,rgt = 0, curlen = 0;
        while (rgt < n){
            StringBuilder sb = new StringBuilder();
            while (rgt < n && curlen + words[rgt].length() + (rgt -lft) <= maxWidth){
                curlen += words[rgt].length();
                rgt += 1;
            }
            format(lft, rgt - 1, sb, rgt == n);
            rslt.add(sb.toString());
            lft = rgt;
            curlen = 0;
        }
        return rslt;
    }
    private void format(int lft, int rgt, StringBuilder sb, boolean lftAlign){
        if (lftAlign){
            for(int i = lft; i < rgt; i++){
                sb.append(words[i]);
                sb.append(" ");
            }
            sb.append(words[rgt]);
            int rem = maxWidth - sb.length();
            sb.append(getSpace(rem));
            return;
        }
        int slen = 0;
        for(int i = lft; i < rgt; i++){
            slen += words[i].length();
            slen += 1;
        }
        slen += words[rgt].length();
        int remspc = maxWidth - slen;
        int perwd = 0;
        if (lft != rgt){
            perwd = remspc / (rgt -lft);
        }
        int rem = remspc - perwd * (rgt - lft);
        for(int i = lft; i < rgt; i++){
            sb.append( words[i] );
            sb.append(" ");
            sb.append( getSpace(perwd) );
            if (rem > 0){
                sb.append(" ");
                rem -= 1;
            }
        }
        sb.append(words[rgt]);
        if (lft == rgt){
            sb.append( getSpace(maxWidth - words[lft].length()));
        }
    }
    private String getSpace(int n){
        StringBuilder sb = new StringBuilder();
        while (n > 0){
            sb.append(" ");
            n -= 1;
        }
        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna