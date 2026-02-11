class Solution {
    public boolean isPalindrome(int x) {
        
        int palin=0;
        int number=x;

        if(x < 0){
            return false;
        }

        while(number>0){
            
            palin = palin * 10 + number % 10;
            number /= 10;

        }

        // if(x!=palin){
        //     return false;
        // }

        // return true;

        return x == palin;//abordagem mais interessante
    }

}