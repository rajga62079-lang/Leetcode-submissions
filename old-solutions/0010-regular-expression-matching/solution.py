class Solution:
    def isMatch(self, s: str, p: str) -> bool:
        import re
        c=re.fullmatch(p,s)
        return bool(c)
