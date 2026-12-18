class Solution {
    public List<Integer> findPeaks(int[] arr) {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = arr.length;
        for(int i = 1 ; i < n - 1 ; i++){
            if((arr[i] > arr[i-1]) && (arr[i] > arr[i+1])){
                ans.add(i);
            }
            else continue;
        }
        return ans;
    }
}
