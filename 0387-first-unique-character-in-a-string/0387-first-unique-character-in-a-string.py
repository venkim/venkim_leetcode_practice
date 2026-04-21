class Solution:
    def firstUniqChar(self, s: str) -> int:
        frqmap = collections.Counter(s)
        for idx,chq in enumerate(s):
            if frqmap[chq] == 1:
                return idx
        return -1
        