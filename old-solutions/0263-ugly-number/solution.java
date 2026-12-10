class Solution {
    public boolean isUgly(int n) {
        // first method:::
        if(n <= 0 ) return false;
        for(int p : new int[]{2,3,5}){
            while(n % p == 0){
                n = n /p;
            }
        }
        if(n != 1) return false;
        return true;
        // second method ::
        // if(n <= 0 ) return false;
        // while(n % 2 == 0) n = n/2;
        // while(n % 3 == 0 ) n = n/3;
        // while(n % 5 == 0) n = n/5;
        // return n == 1;
    }
}
