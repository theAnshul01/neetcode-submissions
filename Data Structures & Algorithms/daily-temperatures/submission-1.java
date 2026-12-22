class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        Stack<int[]> st = new Stack<>();

        for(int i = 0; i < n; i++){
            int temp = temperatures[i];

            while(!st.isEmpty() && temp > st.peek()[0]) {
                int[] p = st.pop();
                result[p[1]] = i - p[1];
            }
            st.push(new int[]{temp, i});
        }

        return result;
    }
}
