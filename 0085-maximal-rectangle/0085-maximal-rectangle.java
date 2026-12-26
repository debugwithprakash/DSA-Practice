class Solution {
    public int[] findNSE(int[] arr) {
        int n = arr.length;
        int[] nse = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i = n-1; i >= 0; i--) {
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]) st.pop();
            nse[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        return nse;
    }
    public int[] findPSE(int[] arr) {
        int n = arr.length;
        int[] pse = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < n; i++) {
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]) st.pop();
            pse[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        return pse;
    }
    public int findArea(int[] arr) {
        int n = arr.length;
        int maxArea = 0;
        int[] nse = findNSE(arr);
        int[] pse = findPSE(arr);

        for(int i = 0; i < n; i++) {
            int area = arr[i] * (nse[i]-pse[i]-1);
            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
    public int maximalRectangle(char[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        if(matrix.length == 0 || matrix[0].length == 0) return 0;
        int maxArea = 0;
        int[][] prefixSumArray = new int[n][m];
        
        for(int j = 0; j < m; j++) {
            int sum = 0;
            for(int i = 0; i < n; i++) {
                sum += matrix[i][j]-'0';
                if(matrix[i][j] == '0') {
                    prefixSumArray[i][j] = 0;
                    sum = 0;
                }
                else {
                    prefixSumArray[i][j] = sum;
                }
            }
        }

        for(int i = 0; i < n; i++) {
            maxArea = Math.max(maxArea, findArea(prefixSumArray[i]));
        }

        return maxArea;
    }
}