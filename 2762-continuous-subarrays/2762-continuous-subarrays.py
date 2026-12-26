class Solution:
    def continuousSubarrays(self, nums: List[int]) -> int:
        freq = {}
        lft = rgt = cnt = 0
        n = len(nums)
        while rgt < n:
            freq[ nums[rgt] ] = freq.get(nums[rgt],0) + 1
            #while window violates the condition shrink the window
            while max(freq) - min(freq) > 2:
                # Remove lft most element
                freq[ nums[lft] ] -= 1
                if freq[ nums[lft] ] == 0:
                    del freq[ nums[lft] ]
                lft += 1
            # Add count of all Valid subarrays endin at rgt
            cnt += (rgt - lft + 1)
            rgt += 1
        return cnt


# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna