class Solution {
    public int mySqrt(int x) {

        if(x == 0) return 0;

        long newX = x;
        long op = 0;

        for(long i = op; (long)i * i <= newX; i++){
            op = i;
        }

        return (int)op;// cast da variavel op = long retornando int.
    }
}