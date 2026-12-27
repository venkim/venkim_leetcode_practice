class Solution:
    def kSmallestPairs(self, nums1: list[int], nums2: list[int], k: int) -> list[list[int]]:
        pq = []
        m, n = len(nums1), len(nums2)

        dollar = "$"
        pq = []
        seen = set()
        heapq.heappush(pq, [(nums1[0] + nums2[0]), 0, 0])
        seen.add(str(0) + dollar + str(0))

        rslt = []
        while len(rslt) < k:
            curr = heapq.heappop(pq)
            idx1 = curr[1]
            idx2 = curr[2]
            rslt.append([ nums1[idx1], nums2[idx2] ])

            if (idx1 + 1 < m):
                key = "" + str(idx1 + 1) + dollar + str(idx2)
                if key not in seen:
                    seen.add(key)
                    heapq.heappush(pq, [(nums1[idx1+1] + nums2[idx2]), idx1 + 1, idx2])
            

            if (idx2 + 1 < n):
                key = "" + str(idx1) + dollar + str(idx2 + 1)
                if key not in seen:
                    seen.add(key)
                    heapq.heappush(pq, [(nums1[idx1] + nums2[idx2+1]), idx1, idx2+1])
            

        return rslt


# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna