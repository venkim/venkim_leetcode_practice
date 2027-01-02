class Solution:
    def secondHighest(self, s: str) -> int:
        fst = scd = -1
        for chq in s:
            if chq.isdigit():
                num = int(chq)
                if num > fst:
                    scd = fst
                    fst = num
                elif scd < num and num < fst:
                    scd = num
        return scd