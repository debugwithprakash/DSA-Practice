class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;

        int[] nge = new int[m];

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < m; i++) {
            map.put(nums1[i], i);
        }

        Stack<Integer> st = new Stack<>();
        for(int i = n-1; i >= 0; i--) {
            while(!st.isEmpty() && st.peek()<=nums2[i]){
                st.pop();
            }

            if(st.isEmpty()) {
                if(map.containsKey(nums2[i])) {
                    nge[map.get(nums2[i])] = -1;
                } 
            } else {
                if(map.containsKey(nums2[i])) {
                    nge[map.get(nums2[i])] = st.peek();
                } 
            }
            st.push(nums2[i]);
        }

        return nge;
    }
}