class Solution {
    public void merge(int[] arr1, int m, int[] arr2, int n) {
        int arr3[]=new int[m+n];
        int j=0;
        int i=0;
        int k=0;
        while(i<m && j<n){
            if(arr1[i]<=arr2[j]){
                arr3[k]=arr1[i];
                i++;
            }else{
                arr3[k]=arr2[j];
                j++;
            }
            k++;
        }
        while(i<m){
            arr3[k]=arr1[i];
            i++;
            k++;
        }
         while(j<n){
            arr3[k]=arr2[j];
            j++;
            k++;
         }
         for(int a=0; a<m+n; a++){
            arr1[a]=arr3[a];
         }
    }
}