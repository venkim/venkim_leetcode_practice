class Solution:
    def firstStableIndex(self, nums: list[int], k: int) -> int:
        n = len(nums)
        pfxmax = [0]*n
        sfxmin = [0]*n

        pfxmax[0] = nums[0]
        for i in range(1, n):
            pfxmax[i] = max(pfxmax[i-1], nums[i])
        
        sfxmin[n-1] = nums[n-1]
        for i in range(n-2, -1, -1):
            sfxmin[i] = min(sfxmin[i+1], nums[i])

        for i in range(n):
            if pfxmax[i] - sfxmin[i] <= k:
                return i
        return -1        