class Solution {
    public int[] applyOperations(int[] arr) {
        int k = 0 ; int j = arr.length - 1 ; int noz = 0 ;
        for(int i = 0 ; i < arr.length ; i ++){
            if((i+1) < arr.length && arr[i] == arr[i+1]){
                arr[i] = arr[i]*2;
                arr[i+1] = 0;
            }
        }
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] != 0 ){
                arr[k++] = arr[i];
            }else noz++;
        }
        for(int i = arr.length - noz ; i < arr.length ; i ++){
            arr[i] = 0;
        }
        return arr;
    }
}
