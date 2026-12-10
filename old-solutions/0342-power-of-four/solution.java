class Solution {
    public boolean isPowerOfFour(int n) {
        int rem = 0;
        while(n >= 4){
            if(rem == 0){
                rem = n % 4;
            }
            else return false;
            n = n/4;
        }
        if(n == 1 && rem == 0) return true ;
        return false;
    }
}
