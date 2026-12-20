class Solution:
    def addDigits(self, num: int) -> int:
        while num > 9:
            sum = self.getsum(num)
            num = sum
        return num
    def getsum(self, u: int) -> int:
        val = 0
        while u > 0:
            rem = u % 10
            val += rem
            u = u // 10
        return val

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna