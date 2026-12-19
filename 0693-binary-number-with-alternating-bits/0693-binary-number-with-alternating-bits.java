class Solution {
    public boolean hasAlternatingBits(int n) {
        int a=-1;
        while (n>0) {
            int b=n&1;
            if (a==b) {
                return false;
            }
            a=b;
            n=n>>1;
        }
        return true;
    }
}