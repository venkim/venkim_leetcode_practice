class Solution:
    def findKthLargest(self, nums: list[int], k: int) -> int:
        n = len(nums)
        lo, hi = 0, n-1
        while lo <= hi:
            lt, gt = self.partition(nums, lo, hi)
            if n - k < lt:
                hi = lt - 1
            elif n - k > gt:
                lo = gt + 1
            else:
                return nums[lt]
        return -1
    def partition(self, nums: list[int], lo: int, hi: int):
        rndidx = random.randint(lo, hi)
        pivot = nums[rndidx]
        lt, i, gt = lo, lo, hi
        while i <= gt:
            if nums[i] < pivot:
                nums[i], nums[lt] = nums[lt],nums[i]
                i += 1
                lt += 1
            elif nums[i] > pivot:
                nums[i], nums[gt] = nums[gt], nums[i]
                gt -= 1
            else:
                i += 1
        return lt, gt

        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna