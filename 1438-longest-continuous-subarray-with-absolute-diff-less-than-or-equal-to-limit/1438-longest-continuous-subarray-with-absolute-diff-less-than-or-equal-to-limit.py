class Solution:
    def longestSubarray(self, a: list[int], limit: int) -> int:
        n = len(a)

        maxheap = []
        minheap = []
        lft,rgt,maxlen = 0,0,0
        for rgt in range(n):
            heapq.heappush(minheap, ( a[rgt], rgt))
            heapq.heappush(maxheap, (-a[rgt], rgt))

            while -maxheap[0][0] - minheap[0][0] > limit:
                lft = min(minheap[0][1], maxheap[0][1]) + 1

                while maxheap[0][1] < lft:
                    heapq.heappop(maxheap)
                while minheap[0][1] < lft:
                    heapq.heappop(minheap)
                
            maxlen = max(maxlen, rgt - lft + 1)
        return maxlen

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna