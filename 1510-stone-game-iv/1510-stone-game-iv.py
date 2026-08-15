class Solution:
    def winnerSquareGame(self, n: int) -> bool:
        
        @lru_cache(maxsize=None)
        def helper(remain: int):
            if remain == 0:
                return False
            if remain == 1:
                return True
            sq = int(remain ** 0.5)
            for i in range(1, sq + 1):
                if not helper(remain - i*i):
                    return True
            return False
        return helper(n)
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna