class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        d=dict()
        for i in s:
            if i in d.keys():
                d[i]+=1
            else:
                d[i]=1
        l=[]
        if k>len(d):
            return 0
        for i in d.keys():
            l.append(d[i])
        l.sort()
        i,c=0,0
        x=len(d)
        while k!=x:
            c+=l[i]
            i+=1
            x-=1
        return c