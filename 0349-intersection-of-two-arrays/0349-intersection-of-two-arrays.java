class Solution {
    public int[] intersection(int[] arr, int[] arr1) {

        int[] arr2 = new int[Math.min(arr.length, arr1.length)];
        int count=0;
        Arrays.sort(arr);
        for(int i=0; i<arr.length; i++){
                if(i>0 && arr[i]==arr[i-1]){
                    continue;
                }
            for(int j=0; j<arr1.length; j++){
                if(arr[i]==arr1[j]){
                  arr2[count]=arr[i];
                    count++;
                    break;
                }
            }
        }
        return Arrays.copyOf(arr2, count);
    }
}