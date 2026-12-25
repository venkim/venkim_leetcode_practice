class Solution:
    def maxSumMinProduct(self, nums: list[int]) -> int:
        MOD = 10**9 + 7
        n = len(nums)

        # prefix[i] = sum of nums[0:i]
        prefix = [0] * (n + 1)
        for i, v in enumerate(nums):
            prefix[i + 1] = prefix[i] + v

        stack = []          # indices whose values are increasing
        best = 0

        for i in range(n + 1):
            # sentinel 0 at the end flushes the stack (all nums are >= 1)
            cur = nums[i] if i < n else 0

            while stack and nums[stack[-1]] >= cur:
                mid = stack.pop()
                # i is the next smaller-or-equal index, stack[-1] is the previous smaller
                lft = stack[-1] + 1 if stack else 0
                total = prefix[i] - prefix[lft]
                best = max(best, nums[mid] * total)

            stack.append(i)

        return best % MOD

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna