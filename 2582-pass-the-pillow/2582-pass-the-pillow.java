class Solution {
    public int passThePillow(int n, int time) {
        int current=1;
        int direction=1;

        while (time>0) {
            current=current+direction;

            if (current==n || current==1) {
                direction=-direction;
            }
            time--;
        }

        return current;
    }
}