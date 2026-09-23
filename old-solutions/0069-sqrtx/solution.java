class Solution {
    public int mySqrt(long x) {
        if(x == 0 || x == 1) return (int)x;
        long left = 1;
        long right = x;
        long ans = 0 ;
        while(left <= right){
            long mid = left + (right - left)/2;
            if(mid * mid == x){
                return (int) mid;
            }
            else if(mid * mid > x){
                ans = mid;
                right = mid - 1;
            }
            else left = mid + 1;
        }
        return (int)ans - 1;
    }
}
