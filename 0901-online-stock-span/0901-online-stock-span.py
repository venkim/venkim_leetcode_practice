class StockSpanner:

    def __init__(self):
        self.stk = []
        

    def next(self, price: int) -> int:
        rslt = 1
        while self.stk and self.stk[-1][0] <= price:
            rslt += self.stk.pop()[1]
        self.stk.append([price, rslt])
        return rslt

            

        


# Your StockSpanner object will be instantiated and called as such:
# obj = StockSpanner()
# param_1 = obj.next(price)

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna