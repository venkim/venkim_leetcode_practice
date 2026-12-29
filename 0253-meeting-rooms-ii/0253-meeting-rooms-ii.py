class Solution:
    def minMeetingRooms(self, intervals: List[List[int]]) -> int:
        if not intervals:
            return 0
        n = len(intervals)
        intervals.sort(key=lambda x: x[0])

        freerooms = []
        # add the first meeting
        heapq.heappush(freerooms, intervals[0][1])

        rslt = 1
        # for all the remaining meeting rooms
        for i in range(1,n):
            curr = intervals[i]
            while freerooms and freerooms[0] <= curr[0]:
                heapq.heappop(freerooms)
            
            heapq.heappush(freerooms, curr[1])
            rslt = max(rslt, len(freerooms))
        return rslt

