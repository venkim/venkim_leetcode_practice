class MedianFinder:

    def __init__(self):
        self.minpq = []
        self.maxpq = []
        
    def addNum(self, num: int) -> None:
        heapq.heappush(self.minpq, num)
        
    def findMedian(self) -> float:
        while len(self.minpq) > len(self.maxpq):
            elem = heapq.heappop(self.minpq)
            heapq.heappush(self.maxpq, -1*elem)
        
        while len(self.maxpq) > len(self.minpq):
            elem = heapq.heappop(self.maxpq)
            heapq.heappush(self.minpq, -1*elem)  

        if len(self.minpq) > len(self.maxpq):
            return self.minpq[0]
        elif len(self.maxpq) > len(self.minpq):
            return -1*self.maxpq[0]
        else:
            a = self.minpq[0]
            b = -1*self.maxpq[0]
            return (a + b)/2
        


# Your MedianFinder object will be instantiated and called as such:
# obj = MedianFinder()
# obj.addNum(num)
# param_2 = obj.findMedian()