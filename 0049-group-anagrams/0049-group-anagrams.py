class Solution:
    def groupAnagrams(self, strs: list[str]) -> list[list[str]]:
        anamap = defaultdict(list)
        for s in strs:
            key = sorted(s)
            anamap["".join(key)].append(s)
        return list( anamap.values() )

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna