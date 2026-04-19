class Solution:
    def countDigitOccurrences(self, nums: list[int], digit: int) -> int:
        rslt = 0
        for x in nums:
            res = self.countDigits(x, digit)
            rslt += res
        return rslt
    def countDigits(self, x: int, digit: int):
        res = 0
        while x > 0:
            rem = x % 10
            if rem == digit:
                res += 1
            x = x // 10
        return res
