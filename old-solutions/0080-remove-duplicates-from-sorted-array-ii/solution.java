class Solution {
    public int removeDuplicates(int[] arr) {
        int n = arr.length;
        int l = 0 ;
        int j = 0 ;
        if(n == 1) return n;
        else {
            for(int i = 0 ; i < n ;i++){
                if(j==0){
                    arr[j] = arr[0];
                    j++;
                    l++;
                }
                if(l < 2){
                        if(i + 1 < n && arr[i] == arr[i+1]){
                            arr[j] = arr[i+1];
                            j++;
                            l++;
                        }
                }
                if (i+1 < n && arr[i] != arr[i+1]){
                    l = 0;
                    arr[j] = arr[i+1];
                    j++;
                    l++;
                }
            }
        }
         return j;
    }
}
