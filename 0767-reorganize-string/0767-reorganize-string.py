class Solution:
    def reorganizeString(self, s: str) -> str:
        slist = list(s)
        frqmap = collections.Counter(slist)

        pq = [(-cnt, chq) for chq, cnt in frqmap.items()]
        heapq.heapify(pq)
    
        rslt = []
        while pq:
            cntfirst, chqfirst = heappop(pq)
            if not rslt or rslt[-1] != chqfirst:
                rslt.append(chqfirst)
                if cntfirst + 1 != 0:
                    heappush(pq, (cntfirst+1, chqfirst)) 
            else:
                if not pq:
                    return ""
                cntsecond,chqsecond = heappop(pq)
                rslt.append( chqsecond )
                if cntsecond + 1 != 0:
                    heappush(pq, (cntsecond + 1, chqsecond))
                heappush(pq, (cntfirst, chqfirst))
        return "".join(rslt)
           
            
            
        return "".join(rslt)

        