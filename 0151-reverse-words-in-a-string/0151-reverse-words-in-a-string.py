class Solution:
    def reverseWords(self, s: str) -> str:
        s.strip()
        s1=''
        l=s.split()
        for i in range(len(l)-1,-1,-1):
            s1+=l[i]+' '
        return s1.strip()