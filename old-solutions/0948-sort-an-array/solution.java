class Solution {
    public int[] sortArray(int[] arr) {
        mergeSort(arr);
        return arr;
    }
    public void mergeSort(int[] arr){
        int n = arr.length;
        if(n == 1) return ;
        int[] left = new int[n/2];
        int[] right = new int[n-n/2];
        int idx = 0;
        // copy paste into left and right
        for (int i = 0 ; i < n/2 ; i++){
            left[i] = arr[idx++];
        }
        for (int i = 0 ; i < n-n/2 ; i++){
            right[i] = arr[idx++];
        }
        // calling mergeSort again
        mergeSort(left);
        mergeSort(right);
        merge(arr , left , right);
    }
    private static void merge(int[] arr , int[] left , int[] right){
        int i = 0 ;
        int j = 0 ;
        int idx = 0;
        while(i < left.length && j < right.length){
            if(left[i] < right[j]){
                arr[idx++] = left[i++];
            }
            else arr[idx++] = right[j++];
        }
        while(i < left.length){
            arr[idx++] = left[i++];
        }
         while(j < right.length){
            arr[idx++] = right[j++];
        }
    }  
    public static void print(int[] arr){
        for(int i = 0 ; i < arr.length ; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
