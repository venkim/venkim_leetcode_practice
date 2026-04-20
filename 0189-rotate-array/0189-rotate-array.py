class Solution:
    def rotate(self, nums: List[int], k: int) -> None:
        """
        Do not return anything, modify nums in-place instead.
        """
        n = len(nums)
        self.reverse(nums, 0, n-1)
        
        k = (n + k) % n
        self.reverse(nums, 0, k-1)
        self.reverse(nums, k, n-1)
    
    def reverse(self, nums: List[int], lo: int, hi: int) -> None:
        while lo < hi:
            self.swap(nums, lo, hi)
            lo += 1
            hi -= 1
    
    def swap(self, nums: List[int], lo: int, hi: int) -> None:
        t = nums[lo]
        nums[lo] = nums[hi]
        nums[hi] = t
        