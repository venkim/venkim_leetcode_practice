class Solution:
    def findCenter(self, edges: list[list[int]]) -> int:
        n = len(edges) + 1
        indeg = [0] * (n+1)
        for edge in edges:
            u = edge[0]
            v = edge[1]
            #print("u = " , u ,  " v = " , v)
            indeg[u] += 1
            indeg[v] += 1
            #print("indeg of u " , indeg[u], " indeg v is " , indeg[v])
        
        for vert in range(1, n+1):
            if indeg[vert] == n - 1:
                return vert
        return -1
        