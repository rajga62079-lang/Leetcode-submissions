class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n == 1)return true;
        if(n <= 0 ) return false;
        int rem = 0;
        int ans = 0;
        while(n != 0){
            if(rem == 0){
                rem = n % 2;
                n = n/2;
            }
            else return false;
        }
        return true;
    }
}
