class Solution {
    public int minMovesToSeat(int[] seats, int[] students) {
        int temp1=0;
        int temp2=0;
        for(int i=0;i<seats.length;i++){
            for(int j=i+1;j<seats.length;j++){
                if(seats[i]>seats[j]){
                    temp1=seats[i];
                    seats[i]=seats[j];
                    seats[j]=temp1;
                }
                if(students[i]>students[j]){
                    temp2=students[i];
                    students[i]=students[j];
                    students[j]=temp2;
                }
            }
        }
        int res=0;
        for(int i=0;i<seats.length;i++){
            res+=(Math.abs(students[i]-seats[i]));
        }
        return res;
    }
}