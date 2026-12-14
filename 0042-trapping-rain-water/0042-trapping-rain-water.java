class Solution {
    public int[] findSuffixMax(int[] arr) {
        int n = arr.length;

        int[] suffixMax = new int[n];
        suffixMax[n-1] = arr[n-1];

        for(int i = n-2; i>=0; i--) {
            suffixMax[i] = Math.max(arr[i], suffixMax[i+1]);
        } 

        return suffixMax;
    }
    public int[] findPrefixMax(int[] arr) {
        int n = arr.length;

        int[] prefixMax = new int[n];
        prefixMax[0] = arr[0];

        for(int i = 1; i < n; i++) {
            prefixMax[i] = Math.max(arr[i], prefixMax[i-1]);
        } 

        return prefixMax;
    }
    public int trap(int[] height) {
        int n = height.length;

        int total = 0;
        int[] srefixMax = findSuffixMax(height);
        int[] prefixMax = findPrefixMax(height);

        for(int i = 0; i < n; i++) {
            int min = Math.min(srefixMax[i], prefixMax[i]);
            if(min > height[i]) total += min - height[i];
        }

        return total;
    }
}