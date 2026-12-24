class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int maxArea = 0;
        int area = 0;
        int nse = n, pse = -1;
        Stack<Integer> st = new Stack<>(); // will store the indices

        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]){
                int idx = st.pop();

                nse = i;
                pse = st.isEmpty() ? -1 : st.peek();
                area = heights[idx] * (nse - pse - 1);
                maxArea = Math.max(maxArea, area);
            }
            st.push(i);
        }

        while(!st.isEmpty()){
            int idx = st.pop();

            nse = n;
            pse = st.isEmpty() ? -1 : st.peek();
            area = heights[idx] * (nse - pse - 1);
            maxArea = Math.max(maxArea, area);
        }

        return maxArea;

    }
}
