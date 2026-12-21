class Solution {
    public int reverseBits(int num) {
        int rev=0;
        for(int i=0; i<32; i++){
            int rem=num&1;
            rev=rev*2+rem;
            num=num>>1;
        }
        return rev;
    }
}