class Solution:
    def kthDistinct(self, arr: list[str], k: int) -> str:
        frqmap = collections.Counter(arr)
        runcnt = 0
        for xstr in arr:
            if frqmap[xstr] == 1:
                runcnt += 1
            if runcnt == k:
                return xstr
        return ""
        