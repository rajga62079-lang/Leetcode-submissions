class Solution {
    public int missingNumber(int[] nums) {
        int l = nums.length;
        int ans = 0;
        int total = l*(l+1)/2;
        for(int i = 0 ; i<l;i++){
            ans += nums[i];
        }
        return total - ans ;
    }
}
