class Solution:
    def findKthLargest(self, nums: list[int], k: int) -> int:
        n = len(nums)
        lo, hi = 0, n-1
        while lo <= hi:
            lt, gt = self.partition(nums, lo, hi)
            #print("idx is ", idx , " elem is " , nums[idx])
            if n - k < lt:
                hi = lt - 1
            elif n - k > gt:
                lo = gt + 1
            else:
                return nums[n-k]
        return -1
    def partition(self, nums:list[int], lo: int, hi: int) -> int:
        rndidx = random.randint(lo, hi)
        elem = nums[rndidx]

        nums[rndidx], nums[hi] = nums[hi],nums[rndidx]
        lft, i, rgt = lo, lo, hi
        while i <= rgt:
            if nums[i] < elem:
                nums[lft], nums[i] = nums[i],nums[lft]
                lft += 1
                i += 1
            elif nums[i] > elem:
                nums[rgt], nums[i] = nums[i], nums[rgt]
                rgt -= 1
            else:
                i += 1
        # now swap the elem into its right place
        
        return lft, rgt



        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna