class Solution {
    public int numberOfMatches(int n) {
        int count=0;
        while(n!=1){
            if(n%2==0){
                int add=n/2;
                count=count+add;
                n=n/2;
            }else{
                int add=(n-1)/2;
                count=count+add;
                n=(n-1)/2+1;
            }
        }
        return count;
    }
}