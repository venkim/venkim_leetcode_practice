class Solution:
    def containsDuplicate(self, nums: List[int]) -> bool:
        a = sorted(nums)
        n = len(a)
        for i in range(1, n):
            if a[i] == a[i-1]:
                return True 
        return False       