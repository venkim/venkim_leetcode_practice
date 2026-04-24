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
        return dash + abs(lft - rgt)       
            

        