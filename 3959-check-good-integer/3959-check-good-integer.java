class Solution {
    public boolean checkGoodInteger(int n) {
        int ds=0;
        int ss=0;
        while(n!=0){
            int x=n%10;
            ds+=x;
            ss+=Math.pow(x,2);
            n/=10;
        }
        return (ss-ds)>=50;
    }
}