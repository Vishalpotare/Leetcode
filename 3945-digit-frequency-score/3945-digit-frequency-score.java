class Solution {
    public int digitFrequencyScore(int num) {
        int temp=num;
        int sum=0;
        for(int i=0; i<=9; i++){
            int count=0;
        while(num!=0){
            int rem=num%10;
            if(rem==i){
                count++;
            }
            num=num/10;
        }
        num=temp;
        if(count>0){
           int sum1=count*i;
            sum=sum+sum1;
        }
        }
        return sum;
    }
}