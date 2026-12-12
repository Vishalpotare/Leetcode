class Solution {
    public int gcdOfOddEvenSums(int n) {
        int count=0;
        int count1=0;
        int sum=0;
        int sum1=0;
        for(int i=1; count==n; i++)
        {
            if(i%2==0)
            {
                sum=sum+i;
                count++;
            }
        }
        for(int i=1; count1==n; i++)
        {
            if(i%2!=0)
            {
                sum1=sum1+i;
                count1++;
            }
        }
        if(sum%n==0 && sum1%n==0)
        {
            return n;
        }
     return 0;
    }
}