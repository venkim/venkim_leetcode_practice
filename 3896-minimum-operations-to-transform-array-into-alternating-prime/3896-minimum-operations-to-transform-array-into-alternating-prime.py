class Solution:
    def minOperations(self, nums: list[int]) -> int:
        rslt = 0
        for idx, val in enumerate(nums):
            if idx % 2 == 0:
                xval = val
                while not self.isPrime(xval):
                    rslt += 1
                    xval += 1
            else:
                xval = val
                while self.isPrime(xval):
                    rslt += 1
                    xval += 1    
            #print("idx = " + str(idx) + " val = " + str(val) + " rslt = " + str(rslt))
        return rslt

    def isPrime(self, u:int) -> bool:
        if (u == 1):
            return False
        if u == 2 or u == 3 or u == 5 or u == 7:
            return True
        for i in range(2, (int)(sqrt(u) + 1), 1):
            if u % i == 0:
                return False
        return True
        