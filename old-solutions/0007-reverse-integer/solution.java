class Solution {
    public int reverse(int x) {
        int ans = 0 ;
        int y = x ;
        if(x > Integer.MAX_VALUE || x < Integer.MIN_VALUE) return 0;
        if(x < 0) x = -x;
        while(x > 0){
            int rem = x % 10;
            x /= 10;
            if( ans > 0 && ans > (Integer.MAX_VALUE - rem)/10 || ans < 0 && ans < (Integer.MIN_VALUE - rem)/10) return 0;
            ans = (ans * 10) + rem;
        }
        if(y<0) ans = -ans;
        return ans;
    }
}
