class Solution:
    def pivotArray(self, nums: List[int], pivot: int) -> List[int]:
        numless, numeq = 0, 0
        for x in nums:
            if x < pivot:
                numless += 1
            elif x == pivot:
                numeq += 1
        n = len(nums)
        rslt = [0] * n
        idx1, idx2, idx3 = 0, numless, numless + numeq
        for i in range(n):
            elem = nums[i]
            if (elem < pivot):
                rslt[idx1] = elem
                idx1 += 1; 
            elif (elem == pivot):
                rslt[idx2] = elem
                idx2 += 1
            else:
                rslt[idx3] = elem
                idx3 += 1
            
        return rslt
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna