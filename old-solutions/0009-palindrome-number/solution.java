class Solution {
    public boolean isPalindrome(int x) {
        int ans = 0;int y = x;int rem = 0;
        boolean flag = false;
        if(x < 0) return false;
        else{
            while(x>0){
                rem = x%10;
                ans = (ans * 10) + rem ;
                x = x/10;
            }
        }
        if( y == ans ) flag = true;
        return flag;
    }
}
