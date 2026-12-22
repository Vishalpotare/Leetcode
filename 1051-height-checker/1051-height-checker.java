class Solution {
    public int heightChecker(int[] heights) {
        int arr[]=new int[heights.length];
        int k=0;
        for(int i=0; i<arr.length; i++,k++){
            arr[k]=heights[i];
        }
        Arrays.sort(arr);
        int count=0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]!=heights[i]){
                count++;
            }
        }
        return count;
    }
}