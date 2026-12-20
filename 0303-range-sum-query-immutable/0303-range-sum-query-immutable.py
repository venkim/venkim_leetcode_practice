class NumArray:
    
    def __init__(self, nums: list[int]):
        self.n = len(nums)
        self.cumsum = [0]*self.n
        #print("num elements is " , self.n)

        self.cumsum[0] = nums[0]
        for i in range(1, self.n):
            #print("doing something with i = " , i)
            self.cumsum[i] = self.cumsum[i-1] + nums[i]
        #print ("printing cumsum" , self.cumsum)

    def sumRange(self, lft: int, rgt: int) -> int:
        if lft == 0:
            return self.cumsum[rgt]
        return self.cumsum[rgt] - self.cumsum[lft -1]


# Your NumArray object will be instantiated and called as such:
# obj = NumArray(nums)
# param_1 = obj.sumRange(left,right)

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna