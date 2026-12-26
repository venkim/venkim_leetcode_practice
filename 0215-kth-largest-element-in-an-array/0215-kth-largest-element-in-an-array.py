class Solution:
    def findKthLargest(self, nums: list[int], k: int) -> int:
        pq = []
        for xval in nums:
            heapq.heappush(pq, xval)
            if len(pq) > k:
                heapq.heappop(pq)
        return pq[0]
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna