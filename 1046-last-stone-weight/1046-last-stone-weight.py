class Solution:
    def lastStoneWeight(self, stones: list[int]) -> int:
        pq = []
        for val in stones:
            heapq.heappush(pq, -1*val) 

        while len(pq) > 1:
            y = -1 *heapq.heappop(pq)
            x = -1 *heapq.heappop(pq)
            if y > x:
                heapq.heappush(pq, x - y)
        if len(pq) > 0:
            return -1 * pq[0]
        return 0

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna