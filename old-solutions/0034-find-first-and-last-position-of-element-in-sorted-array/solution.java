class Solution {
    public int[] searchRange(int[] arr, int target) {
        ArrayList<Integer> ans = new ArrayList<>();

        int n = arr.length;
        if(arr.length == 0) return new int[]{-1 , -1};
        int ans1 = -1;
        int left = 0;
        int right = n - 1;
        while(left <= right){
            int mid = left + (right - left)/2;
            if(arr[mid] == target){
                ans1 = mid; 
                right = mid - 1;
            }
            else if(arr[mid] < target) {
                left = mid + 1;
            }
            else  right = mid - 1;
            
        }
        int ans2 = -1;
        left = 0;
        right = n - 1;
        while(left <= right){
            int mid = left + (right - left)/2;
            if(arr[mid] == target){
                ans2 = mid; 
                left = mid + 1;
            }
            else if(arr[mid] < target) {
                left = mid + 1;
            }
            else  right = mid - 1;
        }
        if(ans1 == -1) return new int[]{-1 , -1};
        return new int[]{ans1 , ans2};
    }
}
