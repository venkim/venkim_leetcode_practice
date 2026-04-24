class Solution:
    def furthestDistanceFromOrigin(self, moves: str) -> int:
        n = len(moves)
        lft,rgt,dash = 0,0,0
        for chq in moves:
            if chq == 'L':
                lft += 1
            elif chq == 'R':
                rgt += 1
            else:
                dash += 1
        
        if (lft == 0 and rgt == 0):
            return n
        cvt2lft = True
        if lft < rgt:
            cvt2lft = False

        pos = 0
        for chq in moves:
            if chq == 'L':
                pos -= 1
            elif chq == 'R':
                pos += 1
            else:
                if cvt2lft:
                    pos -= 1
                else:
                    pos += 1
        return abs(pos)
            

        