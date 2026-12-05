class Solution {
    public int findSpecialInteger(int[] arr) {
        HashMap<Integer,Integer>h=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(!h.containsKey(arr[i]))   h.put(arr[i],1);
            else    h.put(arr[i],h.get(arr[i])+1);
        }
        double x=arr.length/4;
        for(Integer y:h.keySet()){
            if(h.get(y)>x){
                return y;
            }
            else    continue;
        }
        return -1;
    }
}