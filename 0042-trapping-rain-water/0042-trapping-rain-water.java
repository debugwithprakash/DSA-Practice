class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int prefixMax = 0;
        int suffixMax = 0;
        int l = 0;
        int r = n-1;
        int total = 0;
        while(l < r) {
            if(height[l] <= height[r]) {
                if(prefixMax > height[l]) {
                    total += prefixMax - height[l];
                } else {
                    prefixMax = height[l];
                }
                l++;
            } else {
                if(suffixMax > height[r]) {
                    total += suffixMax - height[r];
                } else {
                    suffixMax = height[r];
                }
                r--;
            }
        }
        return total;
    }
}