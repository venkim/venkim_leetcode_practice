# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def createBinaryTree(self, descriptions: List[List[int]]) -> Optional[TreeNode]:
        chdnodevalues= set()
        for desc in descriptions:
            chd = desc[1]
            chdnodevalues.add(chd)
        
        # now that set of chdnodevalues has all the child node values unique
        nodemap = {}
        root = None
        for desc in descriptions:
            parval = desc[0]
            chdval = desc[1]
            isLeft = desc[2]

            parnode, chdnode = None, None
            if parval in nodemap:
                parnode = nodemap.get(parval)
            else:
                parnode = TreeNode(parval)
                nodemap[parval] = parnode
            if chdval in nodemap:
                chdnode = nodemap.get(chdval)
            else:
                chdnode = TreeNode(chdval)
                nodemap[chdval] = chdnode

            if isLeft:
                parnode.left = chdnode
            else:
                parnode.right = chdnode
            if parval not in chdnodevalues:
                root = parnode

        return root;
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna