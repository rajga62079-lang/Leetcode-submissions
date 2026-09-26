class Solution {
    public void rotate(int[] arr, int k) {
        int n = arr.length;
        if(k > n) k = k % n;
        for(int i = 0 ;i < n/2;i++){
            int temp = arr[i];
            arr[i] = arr[n-i-1];
            arr[n-i-1] = temp;
        }
        int a = 0 ;
        int b = k - 1;
        while(a < b){
            int temp = arr[a];
            arr[a] = arr[b];
            arr[b] = temp;
            a++;
            b--;
        }
        int x = k;
        int y = n-1;
        while(x<y){
            int temp = arr[x];
            arr[x] = arr[y];
            arr[y] = temp;
            x++;
            y--;
        }
        for(int val : arr){
            System.out.print(val+" ");
        }
    }
}


