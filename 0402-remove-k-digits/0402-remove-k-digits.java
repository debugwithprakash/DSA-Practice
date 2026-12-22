class Solution {
    public String removeKdigits(String num, int k) {
        int n = num.length();
        
        if(k == n) return "0"; // Edge case

        Stack<Character> st = new Stack<>();

        for(int i = 0; i < n; i++) {
            while(!st.isEmpty() && k>0 && st.peek()-'0' > num.charAt(i)-'0') {
                st.pop();
                k--;
            }
            if(st.isEmpty() && num.charAt(i)=='0') continue; // Dont push Leading zeroes in stack
            st.push(num.charAt(i));
        }
        // If k is remaining then remove elements from last
        while(!st.isEmpty() && k>0) {
            st.pop();
            k--;
        }
        // Building ans
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()) {
            sb.append(st.pop());
        }
        String ans = sb.reverse().toString();

        return ans.length()==0 ? "0" : ans;
    }
}