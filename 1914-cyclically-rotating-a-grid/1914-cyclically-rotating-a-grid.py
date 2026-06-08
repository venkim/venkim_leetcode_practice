class Solution:
    def rotateGrid(self, grid: List[List[int]], k: int) -> List[List[int]]:
        m, n = len(grid), len(grid[0])
        nlayer = min(m//2,n//2)
        for layer in range(nlayer):
            rowlist = []
            collist = []
            vallist = []
            # go with 0 th column
            for row in range(layer, m - 1 - layer):
                rowlist.append(row)
                collist.append(layer)
                vallist.append( grid[row][layer] )
            
            # go with bottom row
            for col in range(layer, n - 1 - layer):
                rowlist.append(m-1-layer)
                collist.append(col)
                vallist.append( grid[m-1-layer][col] )
            
            # go with last col
            for row in range(m - 1 - layer, layer, -1):
                rowlist.append(row)
                collist.append( n - 1 - layer )
                vallist.append( grid[row][n-1-layer])
            
            # go with top row
            for col in range(n-1-layer, layer, -1):
                rowlist.append(layer)
                collist.append(col)
                vallist.append( grid[layer][col] )
            
            totitems = len(vallist)
            kk = (k % totitems)
            for i in range(totitems):
                idx = (i - kk + totitems) % totitems
                grid[rowlist[i]][collist[i]] = vallist[idx]
            
        return grid

            


# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna