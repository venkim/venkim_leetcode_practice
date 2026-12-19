class Solution:
    def minWindow(self, s: str, t: str) -> str:
        if not t or not s:
            return ""
        m, n = len(s), len(t)
        if n > m:
            return ""
        dict_t = Counter(t)
        required = len(dict_t)

        lft,rgt = 0,0
        formed = 0
        wincounts = defaultdict(int)
        rslt = float("inf"),None,None
        while rgt < m:
            chq = s[rgt]
            wincounts[chq] += 1

            if (chq in dict_t and wincounts[chq] == dict_t[chq]):
                formed += 1

            while lft <= rgt and formed == required:
                rolloff = s[lft]

                if rgt - lft + 1 < rslt[0]:
                    rslt = (rgt - lft + 1, lft, rgt)
                
                #shrink the window
                wincounts[rolloff] -= 1
                if (rolloff in dict_t and wincounts[rolloff] < dict_t[rolloff]):
                    formed -= 1
                lft += 1
            rgt += 1
        return "" if rslt[0] == float("inf") else s[rslt[1]: 1 + rslt[2]]

        
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna