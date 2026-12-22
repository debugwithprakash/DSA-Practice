class Solution {
    public int[] findNSE(int[] nums) {
        int n = nums.length;

        int[] nse = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i = n-1; i >= 0; i--) {
            while(!st.isEmpty() && nums[st.peek()] >= nums[i]) {
                st.pop();
            }
            nse[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        return nse;
    }
    
    public int[] findPSEE(int[] nums) {
        int n = nums.length;
        int[] psee = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < n; i++) {
            while(!st.isEmpty() && nums[st.peek()] > nums[i]) {
                st.pop();
            }
            psee[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        return psee;
    }

    public int[] findNGE(int[] nums) {
        int n = nums.length;
        int[] nge = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i = n-1; i >= 0; i--) {
            while(!st.isEmpty() && nums[st.peek()] <= nums[i]) {
                st.pop();
            }
            nge[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        return nge;
    }

    public int[] findPGEE(int[] nums) {
        int n = nums.length;
        int[] pgee = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < n; i++) {
            while(!st.isEmpty() && nums[st.peek()] < nums[i]) {
                st.pop();
            }
            pgee[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        return pgee;
    }
    
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        int[] nse = findNSE(nums);
        int[] psee = findPSEE(nums);
        int[] nge = findNGE(nums);
        int[] pgee = findPGEE(nums);

        long sum = 0;
        long smallestSum = 0;
        long greatestSum = 0;

        for(int i = 0; i < n; i++) {
            long left = i - psee[i];
            long right = nse[i] - i;

            smallestSum += left*right*nums[i];

            left = i - pgee[i];
            right = nge[i] - i;

            greatestSum += left*right*nums[i];            
        }
        sum += greatestSum - smallestSum;

        return sum;
    }
}