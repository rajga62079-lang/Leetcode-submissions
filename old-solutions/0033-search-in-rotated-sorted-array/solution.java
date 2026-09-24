class Solution {
    public int search(int[] arr, int target) {
        int n = arr.length;
        int k = 0 ;
        int left = 0;
        int right = n - 1;
        while(left <= right){
            int mid = left + (right - left)/2;
            if((mid < n-1 ) && arr[mid] > arr[mid + 1]) {
                k = mid + 1;
                break;
            }else if(mid > 0 && arr[mid] < arr[mid - 1]){
                k = mid ;
                break;
            }else if(arr[left] < arr[mid]) left = mid + 1;
            else right = mid - 1;
        }
        left = 0 ; right = k - 1;
        while (left <= right){
            int mid = left + (right - left)/2;
            if(arr[mid] == target) return mid;
            else if(arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        left = k ; right = n - 1;
        while(left <= right){
            int mid = left + (right - left)/2;
            if(arr[mid] == target) return mid;
            else if(arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }
}
