class Solution {
    public int minOperations(int[] arr, int k) {
        int count=0;
        int sum=0;
        for(int i=0; i<arr.length; i++){
            sum=sum+arr[i];
        }
        while(sum!=0){
            if(sum%k==0){
                break;
            }
            sum--;
            count++;
        }
        return count;
    }
}