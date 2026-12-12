class Solution {
    public int scoreOfString(String s) {
        int sum=0;
        for(int i=0; i<s.length()-1; i++){
            int value= (int)s.charAt(i)-(int)s.charAt(i+1);
            if(value<0){
                value=-value;
            }
            sum=sum+value;
        }
        return sum;
    }
}
