class Solution:
    def isPalindrome(self, x: int) -> bool:
        rev=0
        bool=False
        c=x
        while x>0:
            r=x%10
            rev=rev*10+r
            x=x//10
        if rev==c:
            return True
        else:
            return False
        
        
        
