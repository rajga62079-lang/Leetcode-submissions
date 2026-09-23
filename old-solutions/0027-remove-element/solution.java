class Solution {
    public int removeElement(int[] arr, int val) {
        int n = arr.length;
        if(n == 0) return 0;
        int j = 0;
        for(int i = 0 ; i < n ; i++){
                if(arr[i] != val){
                    arr[j] = arr[i];
                    j++;
                }
        }
        return j;
    }
}
