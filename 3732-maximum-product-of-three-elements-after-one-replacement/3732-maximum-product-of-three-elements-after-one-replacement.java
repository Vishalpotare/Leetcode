class Solution {
    public long maxProduct(int[] nums) {

        int max=0;
        int max2=0;

        for(int i=0; i <nums.length; i++) {

            int num = Math.abs(nums[i]);

            if(num>=max) {
                max2=max;
                max=num;
            }
            else if(num>max2) {
                max2=num;
            }
        }

        return max*1L*max2*100000;
    }
}