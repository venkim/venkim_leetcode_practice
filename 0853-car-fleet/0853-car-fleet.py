class Solution:
    def carFleet(self, target: int, position: List[int], speed: List[int]) -> int:
        posspd = sorted(zip(position, speed))
        reachtimes = [float(target - p)/s for p,s in posspd]
        n = len(position)
        numFleet = 1
        prevTgtReach = reachtimes[-1]
        for i in range(n-2, -1, -1):
            curTgtReach = reachtimes[i]
            if curTgtReach > prevTgtReach:  # takes longer to reach target, then fleet adds
                numFleet += 1               # add fleet cnt and update prev to slower one
                prevTgtReach = curTgtReach
        return numFleet
        