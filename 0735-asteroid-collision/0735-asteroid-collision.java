class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;
        Stack<Integer> st = new Stack<>();

        for(int a : asteroids) {
            if(st.isEmpty() || a>0) {
                st.push(a);
            } 
            else {
                // If Stack in not empty and peek is +ve and Absolute value of peek is less than a
                while(!st.isEmpty() && st.peek()>0 && st.peek()<Math.abs(a)) {
                    st.pop();
                }
                // If sign is not same then push absalute greater value
                if(!st.isEmpty() && st.peek()==Math.abs(a)) {
                    st.pop();
                } else if(st.isEmpty() || st.peek()<0) {
                    st.push(a);
                }
            }
        }

        int[] ans = new int[st.size()];
        for(int i = st.size()-1; i>=0; i--) {
            ans[i] = st.pop();
        }

        return ans;
    }
}