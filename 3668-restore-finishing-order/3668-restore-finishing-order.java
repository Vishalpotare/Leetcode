class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        int count=0;
        int arr3[]=new int[friends.length];
        for(int i=0; i<order.length; i++){
            for(int j=0; j<friends.length; j++){
                if(order[i]==friends[j]){
                    arr3[count]=order[i];
                    count++;
                    break;
                }
            }
        }
        return arr3;
    }
}