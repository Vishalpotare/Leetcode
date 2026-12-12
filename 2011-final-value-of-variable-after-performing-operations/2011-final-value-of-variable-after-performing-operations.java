class Solution {
    public int finalValueAfterOperations(String[] str) {
        int x=0;
        int length=str.length;
        for(int i=0; i<length; i++){
            if(str[i].equals("--X") || str[i].equals("X--")){
              x--;
            }
            else  if(str[i].equals("++X") || str[i].equals("X++")){
              x++;
            }
        }
        return x;
    }
}