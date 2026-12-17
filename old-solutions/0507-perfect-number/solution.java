class Solution {
    public boolean checkPerfectNumber(int num) {
        if(num == 1) return false;
        int  n = num;
        for(int i = 1 ; i <= (num/2) + 1 ; i++){
            if(num % i== 0) n = n - i;
        }
        if(n == 0) return true;
        return false;
    }
}
