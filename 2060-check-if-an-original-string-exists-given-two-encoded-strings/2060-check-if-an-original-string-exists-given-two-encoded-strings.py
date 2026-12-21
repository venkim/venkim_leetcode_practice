from functools import lru_cache

class Solution:
    def possiblyEquals(self, s1: str, s2: str) -> bool:
        n, m = len(s1), len(s2)

        @lru_cache(None)
        def dfs(i, j, diff):
            if i == n and j == m:
                return diff == 0

            # s1 is behind (or aligned) and next token is a number
            if diff <= 0 and i < n and s1[i].isdigit():
                num = 0
                for k in range(i, min(i + 3, n)):
                    if not s1[k].isdigit():
                        break
                    num = num * 10 + int(s1[k])
                    if dfs(k + 1, j, diff + num):
                        return True
                return False

            # s2 is behind (or aligned) and next token is a number
            if diff >= 0 and j < m and s2[j].isdigit():
                num = 0
                for k in range(j, min(j + 3, m)):
                    if not s2[k].isdigit():
                        break
                    num = num * 10 + int(s2[k])
                    if dfs(i, k + 1, diff - num):
                        return True
                return False

            # letter consumed by a wildcard from the other side
            if diff < 0 and i < n:
                return dfs(i + 1, j, diff + 1)
            if diff > 0 and j < m:
                return dfs(i, j + 1, diff - 1)

            # aligned: both are letters and must match
            if diff == 0 and i < n and j < m and s1[i] == s2[j]:
                return dfs(i + 1, j + 1, 0)

            return False

        return dfs(0, 0, 0)

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna