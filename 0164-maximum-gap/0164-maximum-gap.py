class Bucket:
    def __init__(self):
        self.used = False
        self.minval = float("inf")
        self.maxval = float("-inf")
class Solution:
    def maximumGap(self, nums: List[int]) -> int:
        if len(nums) < 2:
            return 0
        n,mini, maxi = len(nums), min(nums), max(nums)


        bktsize = max(1, (maxi - mini) // (n-1))
        bktnum = (maxi - mini) // bktsize + 1
        buckets = [Bucket() for _ in range(bktnum)]

        for num in nums:
            idx = (num - mini) // bktsize
            buckets[idx].used = True
            buckets[idx].minval = min(num, buckets[idx].minval)
            buckets[idx].maxval = max(num, buckets[idx].maxval)
        
        prevBucketMax = mini
        maxgap = 0
        for bucket in buckets:
            if not bucket.used:
                continue
            maxgap = max(maxgap, bucket.minval - prevBucketMax)
            prevBucketMax = bucket.maxval
        
        return maxgap
        