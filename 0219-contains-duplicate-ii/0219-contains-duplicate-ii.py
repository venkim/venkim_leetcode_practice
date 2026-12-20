class Solution:
    def containsNearbyDuplicate(self, nums: list[int], k: int) -> bool:
        posmap = defaultdict(int)
        for idx, val in enumerate(nums):
            if val in posmap:
                if idx - posmap[val] <= k:
                    return True
            posmap[val] = idx
        return False

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna