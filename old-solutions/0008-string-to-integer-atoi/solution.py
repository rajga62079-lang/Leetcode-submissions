class Solution:
    def myAtoi(self, s: str) -> int:
        s = s.lstrip()
        i=0
        sign=1
        if not s:
            return 0
        if s[i]=="+":
            i+=1
        elif s[i]=="-":
            i+=1
            sign=-1
        num=0
        while i<len(s):
            cur=s[i]
            if not cur.isdigit():
                break
            else:
                num=num*10+int(cur)
            i+=1
        num=num*sign
        if num> 2**31-1:
            return 2**31-1
        elif num <=  -2**31:
            return -2**31
        else:
            return num
        

        

