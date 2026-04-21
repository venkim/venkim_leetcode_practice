class Solution:
    def reverse(self, x: int) -> int:
        val = 0
        sign = 1
        if x < 0:
            sign = -1
            x = -1 * x 
       
        while x > 0:
            rem = x % 10
            #print("rem is " + str(rem))
            if 2**31 // 10 < val:
                return 0
            else:
                val = val * 10 + rem
            x = x // 10
        return val*sign
        