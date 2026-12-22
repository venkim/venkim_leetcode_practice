class Logger:

    def __init__(self):
        self.oldtimestamp = -1000
        self.nlogmap = defaultdict(int)
        self.ologmap = defaultdict(int)

    def shouldPrintMessage(self, timestamp: int, message: str) -> bool:
        if timestamp - 10 >= self.oldtimestamp:
            self.oldtimestamp = timestamp
            self.ologmap = self.nlogmap
            self.nlogmap = defaultdict(int)

        if message in self.nlogmap:
            return False

        if message in self.ologmap and timestamp - self.ologmap[message] < 10:
            return False

        self.nlogmap[message] = timestamp
        return True


# Your Logger object will be instantiated and called as such:
# obj = Logger()
# param_1 = obj.shouldPrintMessage(timestamp,message)

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna