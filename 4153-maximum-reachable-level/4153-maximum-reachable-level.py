class Solution:
    def maxLevel(self, x: int, fastRate: int, slowRate: int, t: int) -> int:
        while t > 0:
            if x < 70:
                if t >= fastRate:
                    t -= fastRate
                    x += 1
                else:
                    return 100 if x > 100 else x
            else:
                if t >= slowRate:
                    t -= slowRate
                    x += 1
                else:
                    return 100 if x > 100 else x
        if x > 100:
            return 100
        return x




# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna