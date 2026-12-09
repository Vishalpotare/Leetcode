class Solution {
    public double average(int[] nums) {
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        int sum=0;
        for(int i=0; i<nums.length; i++){
            if(nums[i]>max){
                max=nums[i];
            }
            if(nums[i]<min){
                min=nums[i];
            }
        }
        int count=0;
        for(int i=0; i<nums.length; i++){
            if(nums[i]!=max && nums[i]!=min){
                sum=sum+nums[i];
                count++;
            }
        }
        double Average=(double)sum/count;
        return Average;
    }
}