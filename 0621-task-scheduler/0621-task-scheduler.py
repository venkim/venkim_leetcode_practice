class Solution:
    def leastInterval(self, tasks: list[str], n: int) -> int:
        frqmap = collections.Counter(tasks)
        pq = [(-cnt) for chq, cnt in frqmap.items()]
        heapq.heapify(pq)

        print("pq is " , pq)

        rslt = 0
        while pq:
            stored = []
            for i in range(1 + n):
                if pq:
                    rslt += 1
                    frq = -1*heapq.heappop(pq)
                    if frq > 1:
                        stored.append(-frq + 1)
                elif len(stored) > 0:
                    rslt += 1
            
            for x in stored:
                heapq.heappush(pq, x)
        return rslt


                

        