class Solution:
    def leastInterval(self, tasks: list[str], n: int) -> int:
        frqmap = collections.Counter(tasks)
        srtd = dict( sorted(frqmap.items(), key = lambda x: (-x[1])) )
        pq = [(-count, key) for key,count in srtd.items()]
        heapq.heapify(pq)

        #print("pq size is " , len(pq))
        rslt = 0
        while pq:
            stored = []
            for i in range(n+1):
                if pq:
                    rslt += 1
                    curr = heapq.heappop(pq)
                    if -1*curr[0] > 1:
                        stored.append((curr[0] + 1, curr[1]))
                elif len(stored) > 0:
                    rslt += 1
                #print("rslt is " , rslt)
            #print("stored is ", stored)
            for x in stored:
                heapq.heappush(pq, x)
        return rslt