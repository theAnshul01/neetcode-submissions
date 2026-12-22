class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        Stack<int[]> st = new Stack<>();

        for(int i = n-1; i >= 0; i--){
            int temp = temperatures[i];

            while(!st.isEmpty() && st.peek()[0] <= temp){
                st.pop();
            }

            result[i] = st.isEmpty() ? 0 : st.peek()[1] - i;

            st.push(new int[]{temp, i});
        }

        return result;
    }
}
