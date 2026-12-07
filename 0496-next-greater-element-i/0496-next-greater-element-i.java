class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;

        Stack<Integer> st = new Stack<>();
        int[] nge = new int[m];

        // Copy nums1 in HashMap
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int k = 0; k < m; k++) {
            map.put(nums1[k], k);
        }

        for(int i = n-1; i >= 0; i--) {
            while(!st.isEmpty() && st.peek()<=nums2[i]) {
                st.pop();
            }
            if(st.isEmpty()) {
                if(map.containsKey(nums2[i])) {
                    nge[map.get(nums2[i])] = -1;
                }
                st.push(nums2[i]);
            } else {
                if(map.containsKey(nums2[i])) {
                    nge[map.get(nums2[i])] = st.peek();
                }
                st.push(nums2[i]);
            }
        }
        return nge;
    }
}