class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int count = 0;
        for (int i = 0; i < flowerbed.length; i++) {            // changed: need the index
            if (flowerbed[i] == 0                               // changed: check plot
                    && (i == 0 || flowerbed[i - 1] == 0)        // and left
                    && (i == flowerbed.length - 1 || flowerbed[i + 1] == 0)) {  // and right
                flowerbed[i] = 1;   // new: plant it
                count++;
            }
        }
        if (count >= n) return true;                            // changed condition
        return false;
    }
}