class Solution:
    def isNumber(self, s: str) -> bool:
        import re
        validNumber=r'^[+-]?((\d+(\.\d*)?)|(\.\d+))([eE][+-]?\d+)?$'
        return bool(re.match(validNumber,s))
