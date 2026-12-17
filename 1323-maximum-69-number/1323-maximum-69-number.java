class Solution {
    public int maximum69Number (int num) {
        int count=0;
        int temp=num;
        while(temp!=0){
            temp=temp/10;
            count++;
        }
        int arr[]=new int[count];
        for(int i=arr.length-1; i>=0; i--){
            arr[i]=num%10;
            num=num/10;
        }
        int max=9;
        for(int i=0; i<arr.length; i++){
            if(max>arr[i]){
              arr[i]=max;
              break;
            }
        }
        int result=0;
           for(int i=0; i<arr.length; i++) {
            result=result*10+arr[i];
        }
        return result;
    }
}