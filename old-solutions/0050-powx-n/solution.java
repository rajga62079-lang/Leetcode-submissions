class Solution {
    public double myPow(double x, int n) {
        long binform = n;
        double ans = 1;
        if(binform < 0){
            binform = -binform;
        }
        if(n == 0 ) return 1;
        while(binform > 0){
            if(binform % 2 == 1) ans *= x;
            x *= x;
            binform /= 2;
        }
        if(n < 0) return 1/ans;
        else return ans;
    }
}
