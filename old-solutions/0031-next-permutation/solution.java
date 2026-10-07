class Solution {
    public void nextPermutation(int[] arr) {
        int pivot = -1;
        int n = arr.length ;
        for(int i = n-2; i >= 0 ; i --){
            if(arr[i] < arr[i+1]) {
                pivot = i;
                break;
            }
        }
        if(pivot == -1) {
            reverse(arr , 0 , n-1); return;
        }
        // if(pivot == n-2){
        //     swap(arr , pivot , n-1); return;
        // }
        int j = n - 1;  
        while(j > pivot && arr[j] <= arr[pivot]){
                j--;
        }
        swap(arr , pivot , j);
        reverse(arr , pivot + 1, n-1);

    }
    public void reverse(int[] arr , int i , int j){
      while(i<j) 
      { 
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        i++; 
        j--;
    }
    }
    public void swap(int[]arr , int st , int end){
        int temp = arr[st];
        arr[st] = arr[end];
        arr[end] = temp;
    }
}
