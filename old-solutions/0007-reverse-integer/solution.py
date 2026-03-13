class Solution:
    def reverse(self, x: int) -> int:


        rev=0
        sign=-1 if x<0 else 1
        x=abs(x)

        while x!=0:
            r=x%10
            rev=rev*10+r
            x//=10
        rev=sign*rev
        if rev>2**31-1:
            return 0
        elif rev< -2**31:
            return 0
        return rev
        
