class Solution:
    def largestInteger(self, n: int, s: int) -> int:
        r=[]
        if s==0:
            return s
        for i in range(1,10**n):
            s1=0
            for j in str(i):
                s1+=int(j)
            if s1==s:
                r.append(i)
        if r==[]:
            return -1
        else:
            return max(r)