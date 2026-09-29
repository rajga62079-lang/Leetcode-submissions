class Solution {
    public int maximumCount(int[] arr) {
        int pos = 0 ;
        int neg = 0 ;
        int n = arr.length;
        int left = 0 ; int right = n - 1;
        // counting positive::::
        while(left <= right){
            int mid = left + (right - left) / 2;
            if(arr[mid] == 0 && (mid+1 < n) && arr[mid + 1] > 0) {
                pos = n - mid - 1;
                break;
            }else if(arr[0] > 0 ) {
                pos = arr.length;
                break;
            }
            else if(arr[mid] > 0 && (mid - 1) >= 0 && (arr[mid - 1] <= 0 )) {
                pos = n - mid;
                break;
            }
            else if(arr[mid] < 0 ) left = mid + 1;
            else right = mid - 1;
        }
        //counting negative number:::
        left = 0 ;
        right = n - 1;
        while(left <= right){
            int mid = left + (right - left) / 2;
            if(arr[mid] == 0 && (mid - 1 >= 0) && arr[mid - 1] < 0) {
                neg = mid;
                break;
            }else if (arr [arr.length- 1] < 0) {
                neg = arr.length ;break;
            }
            else if(arr[mid] < 0 && (mid + 1) < n && (arr[mid + 1] >= 0 )) {
                neg = mid + 1;
                break;
            }
            else if(arr[mid] > 0 ) right = mid - 1;
            else left = mid + 1;
        }
        if(neg > pos) return neg;
        else return pos;
    }
}
