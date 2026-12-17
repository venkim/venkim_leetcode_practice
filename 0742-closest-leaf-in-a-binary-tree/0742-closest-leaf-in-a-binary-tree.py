# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def findClosestLeaf(self, root: TreeNode | None, k: int) -> int:
        graph = collections.defaultdict(list)

        self.dfs(root, graph)
        q = collections.deque()
        for node in graph:
            if node and node.val == k:
                q.append(node)
        seen = set(q)
        while q:
            curr = q.popleft()
            if curr:
                if len( graph[curr] ) <= 1:
                    return curr.val
                for neigh in graph[curr]:
                    if neigh not in seen:
                        seen.add(neigh)
                        q.append( neigh )

    def dfs(self, curr:TreeNode, graph: defaultdict[list] ,par = None):
        if curr:
            graph[curr].append(par)
            graph[par].append(curr)

            self.dfs(curr.left, graph, curr)
            self.dfs(curr.right, graph, curr)


# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna