class Solution {
    public boolean isPowerOfThree(int n) {
        if(n == 1) return true;
        if(n <= 0) return false;
        if(n == 2 ) return false;
        int rem = 0;
        int ans = 0;
        while(n >= 3){
            if(rem == 0){
                rem = n%3;
                if(n == rem || n == rem - 1) return false;
            }
            else return false;
            n = n/3;
        }
        if(n == 1 && rem == 0) return true;
        return false;
    }
}
