class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        if len(s) != len(t):
            return False
        frqsmap = collections.Counter(s)
        for chq in t:
            if chq not in frqsmap or frqsmap[chq] == 0:
                return False
            frqsmap[chq] -= 1
        return True
            
        