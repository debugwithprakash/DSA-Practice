class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        Stack<Integer> st = new Stack<>();
        int[] nge = new int[m];
        for(int i = n-1; i >= 0; i--) {
            while(!st.isEmpty() && st.peek()<=nums2[i]) {
                st.pop();
            }
            if(st.isEmpty()) {
                for(int j = 0; j < m; j++) {
                    if(nums1[j]==nums2[i]) {
                        nge[j] = -1;
                        break;
                    }
                }
                st.push(nums2[i]);
            } else {
                for(int j = 0; j < m; j++) {
                    if(nums1[j]==nums2[i]) {
                        nge[j] = st.peek();
                        break;
                    }
                }
                st.push(nums2[i]);
            }
        }
        return nge;
    }
}