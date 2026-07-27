class Solution {
public:
    int maxArea(vector<int>& height) {
    int left = 0,right = height.size()-1;
    int maxWater = 0;
    while(left < right){
        int wt = right - left;
        int ht = min(height[right] , height[left]);
        int area = wt * ht;
        maxWater = max(area , maxWater);
        if(height[left] < height[right]) left++;
        else if(height[left] > height[right]) right--;
        else{
            left++;
            right--;
        }
    }
        return maxWater;

    }
};
