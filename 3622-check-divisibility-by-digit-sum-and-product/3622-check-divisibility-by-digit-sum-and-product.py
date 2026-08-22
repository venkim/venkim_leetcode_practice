class Solution:
    def checkDivisibility(self, n: int) -> bool:
        digsum = self.getSum(n)
        digprd = self.getPrd(n)
        #print("digsum is " ,  digsum)
        #print("digprd is " , digprd)
        if n % (digsum + digprd) == 0:
            return True
        return False

    def getSum(self, n: int) -> int:
        sum = 0
        while n > 0:
            sum += (n % 10)
            n = n // 10
        return sum
    def getPrd(self, n: int) -> int:
        prd = 1
        while n > 0:
            prd = prd * (n % 10)
            n = n // 10
        return prd

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna