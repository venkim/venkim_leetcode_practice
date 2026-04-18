class Solution:
    def carFleet(self, target: int, position: List[int], speed: List[int]) -> int:
        posspd = sorted(zip(position,speed));
        time2target = [(target - pos)/spd for pos, spd in posspd]
        numfleet, n = 1, len(position)
        prevtime2tgt = time2target[-1]
        for i in range(n-2, -1, -1):
            curtime2tgt = time2target[i]
            # if prev fleet would take less time than current 
            # then fleets increase and prev is set to curr
            if prevtime2tgt < curtime2tgt:
                numfleet += 1
                prevtime2tgt = curtime2tgt
        return numfleet

