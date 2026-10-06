class Solution {
    public void moveZeroes(int[] arr) {
        int k = 0; int j = arr.length - 1; int noz = 0;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] != 0){
                arr[k++] = arr[i];
            }else noz++;
        }
        for(int i = arr.length - noz ; i < arr.length ;i++){
            arr[i] = 0;
        }

    }
}
