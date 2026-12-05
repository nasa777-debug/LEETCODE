class Solution:
    def findSpecialInteger(self, arr: list[int]) -> int:
        d=Counter(arr)
        for i in d.keys():
            if(d[i]>int(0.25*len(arr))):
                return i