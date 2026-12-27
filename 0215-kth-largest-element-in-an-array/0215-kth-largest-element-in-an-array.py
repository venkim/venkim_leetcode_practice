class Solution:
    def findKthLargest(self, a: list[int], k: int) -> int:
        n = len(a)
        lo, hi = 0, n - 1
        # use hoare select - without sorting - supposed n - but worst case of n ** 2
        while lo <= hi:
            lox, hix = self.partition(a, lo, hi)
            if n - k < lox:
                hi = lox - 1
            elif n - k > hix:
                lo = hix + 1
            else:
                return a[n - k]
        return -1
    def partition(self, a: list[int], lo: int, hi: int):
        rndidx = random.randint(lo, hi)
        pivot = a[rndidx]

        a[rndidx],a[hi] = a[hi],a[rndidx]
        lt, i, gt = lo, lo, hi
        while i <= gt:
            if a[i] < pivot:
                a[lt], a[i] = a[i], a[lt]
                i += 1
                lt += 1
            elif a[i] > pivot:
                a[i], a[gt] = a[gt], a[i]
                gt -= 1
            else:
                i += 1
        return lt,gt

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna