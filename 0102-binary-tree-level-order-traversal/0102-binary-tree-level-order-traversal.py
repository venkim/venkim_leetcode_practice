# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def levelOrder(self, root: Optional[TreeNode]) -> List[List[int]]:
        rslt = []
        if not root:
            return rslt
            
        self.helper(root, 0, rslt)
        return rslt
    def helper(self,curr: Optional[TreeNode], lvl:int, rslt:List[List[int]]):
        if lvl == len(rslt):
            rslt.append([])
        rslt[lvl].append(curr.val)

        if curr.left:
            self.helper(curr.left, lvl+1, rslt)
        if curr.right:
            self.helper(curr.right, lvl+1, rslt)


        