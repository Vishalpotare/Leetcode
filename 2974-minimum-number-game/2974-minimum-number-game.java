import java.util.Arrays;

class Solution {
    public int[] numberGame(int[] nums) {
        Arrays.sort(nums);
        int[] res = new int[nums.length];
        int k=0;
        for(int i=0; i<nums.length; i=i+2) {

            res[k]=nums[i+1];
            res[k+1]=nums[i];

            k=k+2;
        }

        return res;
    }
}