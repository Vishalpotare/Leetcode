class Solution {
    public int[] sortEvenOdd(int[] arr) {
        for(int i=0; i<arr.length-2; i+=2){
            for(int j=i+2; j<arr.length; j+=2){
                if(arr[i]>=arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
          for(int i=1; i<arr.length-2; i+=2){
            for(int j=i+2; j<arr.length; j+=2){
                if(arr[i]<arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
    }
}
return arr;
    }
}