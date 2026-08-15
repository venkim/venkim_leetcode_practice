class Solution:
    def maxSubarrayLength(self, nums: List[int], k: int) -> int:
        lft,maxlen = 0,0
        frqmap = Counter()
        for rgt, chq in enumerate(nums):
            frqmap[ chq ] += 1
            while frqmap[chq] > k:
                frqmap[ nums[lft] ] -= 1
                lft += 1
            maxlen = max(maxlen, rgt - lft + 1)
        return maxlen

        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna