// class Solution {
//     public int fib(int n) {
//         return fibo(n);
//     }
//     public static int fibo(int n){
//         if(n == 0 || n == 1) return n;
//         return fibo(n-1) + fibo(n-2);
//     }
// }

class Solution {
    public int fib(int n){
        if(n == 0 || n == 1) return n;
        int a = 0 ; int b = 1;
        int c ;
        while(n > 1){
            c = a + b;
            a = b ;
            b = c;
            n--;
        }

        return b;
    }
}
