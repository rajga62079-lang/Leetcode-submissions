class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = left ; i <= right ; i++){
            int temp = i;
            boolean ok = true;
            while(temp > 0){
                int num = temp % 10;
                if(num == 0 || i % num != 0) {
                    ok = false;
                    break;
                }
                // if(temp/num == 0) break;
                temp /= 10;
            }
            if(ok) arr.add(i);
        }
        return arr;
    }
    
}
