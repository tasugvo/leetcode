class Solution {
    public boolean isPerfectSquare(int num) {

        if(num == 0) return true;

        long newX = num;
        long op = 0;

        for(long i = op; (long) i * i <= newX; i++){

            if(i * i == newX) return true;

        }

        return false;
        
    }
}