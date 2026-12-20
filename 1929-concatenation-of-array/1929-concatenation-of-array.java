class Solution {
    public int[] getConcatenation(int[] nums) {
        int nums2[]=new int[nums.length+nums.length];
        int k=0;
        for(int i=0; i<nums.length; i++,k++){
            nums2[k]=nums[i];
        }
        for(int i=0; i<nums.length; i++,k++){
            nums2[k]=nums[i];
        }
        return nums2;
    }
}