class Solution {
    public int[] findNSE(int[] heights) {
        int n = heights.length;
        Stack<Integer> st = new Stack<>();
        int[] nse = new int[n];

        for(int i = n-1; i >= 0; i--) {
            while(!st.isEmpty() && heights[st.peek()]>=heights[i]) {
                st.pop();
            }
            nse[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        return nse;
    }
    public int[] findPSE(int[] heights) {
        int n = heights.length;
        Stack<Integer> st = new Stack<>();
        int[] pse = new int[n];

        for(int i = 0; i < n; i++) {
            while(!st.isEmpty() && heights[st.peek()]>=heights[i]) {
                st.pop();
            }
            pse[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        return pse;
    }
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] nse = findNSE(heights);
        int[] pse = findPSE(heights);
        int maxArea = 0;

        for(int i = 0; i < n; i++) {
            int area = heights[i]*(nse[i]-pse[i]-1);
            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
}