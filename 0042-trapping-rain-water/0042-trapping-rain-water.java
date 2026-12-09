class Solution {
    public int[] findPrefixMax(int[] arr) {
        int n = arr.length;
        int[] prefixMaxArr = new int[n];
        prefixMaxArr[0] = arr[0];
        for(int i = 1; i < n; i++) {
            prefixMaxArr[i] = Math.max(prefixMaxArr[i-1], arr[i]);
        }
        return prefixMaxArr;
    }
    public int[] findSuffixMax(int[] arr) {
        int n = arr.length;
        int[] suffixMaxArr = new int[n];
        suffixMaxArr[n-1] = arr[n-1];
        for(int i = n-2; i >= 0; i--) {
            suffixMaxArr[i] = Math.max(suffixMaxArr[i+1], arr[i]);
        }
        return suffixMaxArr;
    }
    public int trap(int[] height) {
        int n = height.length;
        int[] prefixMax = findPrefixMax(height);
        int[] suffixMax = findSuffixMax(height);
        int total = 0;
        for(int i = 0; i < n; i++) {
            int min = Math.min(prefixMax[i], suffixMax[i]);
            if(min > height[i]) {
                total += min - height[i];
            }
        }
        return total;
    }
}