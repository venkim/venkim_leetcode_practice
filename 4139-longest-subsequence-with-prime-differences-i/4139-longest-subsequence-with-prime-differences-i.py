class Solution:
    def longestGoodSubsequence(self, nums: list[int]) -> int:
        self.primes = [True]*101
        self.primes[1] = False
        self.populatePrimes()
        rslt = 0
        n = len(nums)
        if n % 2 == 1:
            rslt = n // 2 + 1
        else:
            rslt = n // 2
        return rslt
    def populatePrimes(self) -> void:
        for i in range(2,101,1):
            if not self.primes[i]:
                continue
            for j in range(i*i, 101, i):
                self.primes[j] = False
            

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna