class Solution:
    def maxDistance(self, colors: List[int]) -> int:
        n = len(colors)
        lo, hi, rslt = 0, n-1, 0
        while (lo < hi):
            if colors[lo] != colors[hi]:
                rslt = max(rslt, hi - lo)
                break;
            else:
                hi -= 1
        
        lo, hi = 0, n-1
        while (lo < hi):
            if colors[lo] != colors[hi]:
                rslt = max(rslt, hi - lo)
                break;
            else:
                lo += 1
        
        return rslt