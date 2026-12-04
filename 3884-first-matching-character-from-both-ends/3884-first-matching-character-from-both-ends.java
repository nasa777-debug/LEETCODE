class Solution {
    public int firstMatchingIndex(String s) {
        int l=0;
        int r=s.length()-1;
        int mc=-1;
        while(l<=r){
            if(s.charAt(l)==s.charAt(r)){
                mc=l;
                break;
            }
            l++;
            r--;
        }
        return mc;
    }
}