class Solution:
    def longestSubarray(self, a: list[int], limit: int) -> int:
        n = len(a)
        maxheap = []
        minheap = []

        maxlen, lft,  rgt = 0,0,0
        for rgt in range(n):
            heapq.heappush(maxheap, (-a[rgt] , rgt) )
            heapq.heappush(minheap, ( a[rgt] , rgt) )

            while - maxheap[0][0] - minheap[0][0] > limit:
                # Move the left pointer to the right until the 
                # condition is satisfied. This ensures we remove
                # the element causing the violation
                lft = min(maxheap[0][1], minheap[0][1]) + 1

                # remove elements from the heaps that are outside
                # the current
                while maxheap[0][1] < lft:
                    heapq.heappop(maxheap)
                while minheap[0][1] < lft:
                    heapq.heappop(minheap)
                
            maxlen = max(maxlen, rgt - lft + 1)
        return maxlen



# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna