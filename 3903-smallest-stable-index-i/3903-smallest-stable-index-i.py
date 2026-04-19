class Solution:
    def firstStableIndex(self, nums: list[int], k: int) -> int:
        n = len(nums)
        for i in range(n):
            if self.maxLargest(i, nums) - self.minSmallest(i, nums) <= k:
                return i
        return -1

    def maxLargest(self, idx: int, a: list[int]) -> int:
        mx = a[0]
        for i in range(0,idx+1, 1):
            mx = max(mx, a[i])
        return mx
    def minSmallest(self, idx: int, a: list[int]) -> int:
        mn = a[idx]
        for i in range(idx, len(a)):
            mn = min(mn, a[i])
        return mn
        