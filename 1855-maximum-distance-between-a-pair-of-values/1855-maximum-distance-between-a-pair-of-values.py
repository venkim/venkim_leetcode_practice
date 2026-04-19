class Solution:
    def maxDistance(self, nums1: List[int], nums2: List[int]) -> int:
        m , n = len(nums1) , len(nums2) 
        rslt = 0
        for i in range(m):
            x = nums1[i]
            idx = self.binsearch(x, i, nums2)
            rslt = max(rslt, idx - i)
        return rslt
    def binsearch(self, x:int, i:int, nums2:List[int]) -> int:
        lo, hi = i, len(nums2) - 1
        rslt = i
        while lo <= hi:
            mid = lo + (hi - lo)//2
            if x <= nums2[mid]:
                rslt = mid
                lo = mid + 1
            else:
                hi = mid - 1
        return rslt
