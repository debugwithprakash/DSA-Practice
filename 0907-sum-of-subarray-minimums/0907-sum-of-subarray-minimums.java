class Solution {
    public int[] findNSE(int[] arr) {
        int n = arr.length;

        int[] nse = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i = n-1; i >= 0; i--) {
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }
            nse[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        return nse;
    }
    public int[] findPSEE(int[] arr) {
        int n = arr.length;

        int[] psee = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < n; i++) {
            while(!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }
            psee[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        return psee;
    }
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int mod = 1000000007;

        long total = 0;
        int[] nse = findNSE(arr);
        int[] psee = findPSEE(arr);

        for(int i = 0; i < n; i++) {
            long left = i - psee[i];
            long right = nse[i] - i;
            long noOfContaining = left*right;
            long totalContrabution = (noOfContaining * arr[i]) % mod;
            total = (total + totalContrabution) % mod;
        }

        return (int)total;
    }
}