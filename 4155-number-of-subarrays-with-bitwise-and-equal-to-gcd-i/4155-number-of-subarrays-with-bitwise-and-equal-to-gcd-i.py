class Solution:
    def countSubarrays(self, nums: list[int]) -> int:
        prev = []
        total = 0

        for i in nums:
            curr = []
            curr.append( (i,i, 1))

            for old_gcd,old_and,old_freq in prev:
                new_gcd = gcd(old_gcd, i) 
                new_and = old_and & i 

                if curr[-1][0] == new_gcd and curr[-1][1] == new_and:
                    curr[-1] = (new_gcd, new_and, curr[-1][-1] + old_freq)
                else:
                    curr.append( (new_gcd, new_and, old_freq) )
            
            for g, a, frq in curr:
                if g == a:
                    total += frq
            prev = curr
        return total

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna