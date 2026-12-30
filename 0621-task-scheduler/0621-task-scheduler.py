class Solution:
    def leastInterval(self, tasks: list[str], n: int) -> int:
        frqmap = collections.Counter(tasks)
        pq = [(-cnt) for key,cnt in frqmap.items()]
        heapq.heapify(pq)

        temp = []
        rslt = 0
        while pq:
            temp = []
            for i in range(1+n):
                if pq: 
                    curr = heapq.heappop(pq)
                    rslt += 1
                    if -1*curr > 1:
                        temp.append( curr + 1 )
                elif len(temp) > 0:
                    rslt += 1
            for x in temp:
                heapq.heappush(pq, x)
        return rslt




        
        