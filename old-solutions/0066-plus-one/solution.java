class Solution {
    public int[] plusOne(int[] arr) {

        int n = arr.length;
        if(n == 0) return arr;
        if(arr[arr.length - 1] != 9){
            arr[n - 1] = arr[n - 1] + 1;
        }
        else{
            int i = n - 1;
            while( i >= 0 && arr[i] == 9){
                arr[i] = 0;
                i--;
            }
            if(i >= 0 ) arr[i] = arr[i] + 1;
            else{
                int[] res = new int[n + 1];
                res[0] = 1;
                return res; 
            }

        }
        return arr;
    }
}
