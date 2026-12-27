class Solution:
    def kClosest(self, points: list[list[int]], k: int) -> list[list[int]]:
        distmap = defaultdict(list)
        for point in points:
            tdis = self.getDistance(point)
            distmap[tdis].append(point)
        
        #sorted_by_val = dict(sorted(scores.items(), key=lambda item: item[1]))
        distmap = dict( sorted(distmap.items()) )

        rslt = []
        for key,val in distmap.items():
            for point in val:
                if k > 0:
                    k -= 1
                    rslt.append(point)
        return rslt
    def getDistance(self, point: list[int]) -> int:
        return point[0]*point[0] + point[1]*point[1]


# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna