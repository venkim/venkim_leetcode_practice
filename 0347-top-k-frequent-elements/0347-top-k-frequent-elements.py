class Solution:
    def topKFrequent(self, nums: list[int], k: int) -> list[int]:
        cntr = Counter(nums)
        frqmap = dict( sorted(cntr.items(), key = lambda x: (x[1]), reverse=True))
        print(" frqmap is ",  frqmap)
        return list( frqmap.keys()) [0:k] 

        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna