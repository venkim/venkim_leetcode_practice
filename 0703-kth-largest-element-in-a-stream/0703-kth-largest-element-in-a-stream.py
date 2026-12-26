class KthLargest:

    def __init__(self, k: int, nums: list[int]):
        self.k = k
        self.pq = nums[0: min(k, len(nums))]
        heapq.heapify(self.pq)

        for i in range(self.k, len(nums)):
            heapq.heappushpop(self.pq, nums[i])

    def add(self, val: int) -> int:
        heapq.heappush(self.pq, val)
        if len(self.pq) > self.k:
            heapq.heappop(self.pq)
        return self.pq[0]
        


# Your KthLargest object will be instantiated and called as such:
# obj = KthLargest(k, nums)
# param_1 = obj.add(val)

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna