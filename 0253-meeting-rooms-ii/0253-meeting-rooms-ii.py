class Solution:
    def minMeetingRooms(self, intervals: list[list[int]]) -> int:
        if not intervals:
            return 0
        n = len(intervals)
        # sort by start time of meetings
        intervals.sort(key= lambda x: x[0])

        # keep a pq of end times so that you can unwind
        freerooms = []
        rslt = 1
        heapq.heappush(freerooms, intervals[0][1])

        for i in range(1,n):
            curr = intervals[i]

            while freerooms and freerooms[0] <= curr[0]:
                heapq.heappop(freerooms)
            
            heapq.heappush(freerooms, curr[1])
            rslt = max(rslt, len(freerooms))
        return rslt
        