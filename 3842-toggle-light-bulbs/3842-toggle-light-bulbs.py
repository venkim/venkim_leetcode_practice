class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        numset = set()
        for bulb in bulbs:
            if bulb in numset:
                numset.remove(bulb)
            else:
                numset.add(bulb)
        rslt = []
        for x in numset:
            rslt.append(x)
        return sorted(rslt)

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna