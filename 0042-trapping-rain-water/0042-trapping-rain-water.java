class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int prefixMax = 0;
        int suffixMax = 0;
        int left = 0;
        int right = n-1;
        int total = 0;
        while(left < right) {
            if(height[left] <= height[right]) {
                if(prefixMax > height[left]) {
                    total += prefixMax-height[left];
                } else {
                    prefixMax = height[left];
                }
                left++;
            } else {
                if(suffixMax > height[right]) {
                    total += suffixMax-height[right];
                } else {
                    suffixMax = height[right];
                }
                right--;
            }
        }
        return total;
    }
}