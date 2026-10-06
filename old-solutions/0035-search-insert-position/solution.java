class Solution {
    public int searchInsert(int[] arr, int target) {
        int left = 0 ; int right = arr.length - 1;
        if(arr[0] > target) return 0;
        else if(arr[right] < target) return right + 1;
        while(left <= right){
            int mid = left + (right - left)/2;
            if(arr[mid] == target) return mid;
            else if(arr[mid] < target){
                if((mid + 1) < arr.length && arr[mid + 1] > target) return mid + 1;
                left = mid + 1;
            }
            else {
                if(mid -1>= 0 && arr[mid - 1] < target) return mid ;
                right = mid - 1;
            }
        }
        return -1;
    }
}
