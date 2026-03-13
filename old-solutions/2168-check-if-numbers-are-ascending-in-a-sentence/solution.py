class Solution:
    def areNumbersAscending(self, s: str) -> bool:
        tokens=s.split()
        c=[]
        is_ascending=True
        for num in tokens:
            if num.isdigit():
                c.append(int(num))
        for i in range(len(c)-1):
            if c[i] >= c[i+1]:
                is_ascending=False
                break
        return is_ascending

