class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] nse = new int[n];
        int[] pse = new int[n];
        nextSmallerElement(heights, nse);
        previousSmallerElement(heights, pse);

        int maxArea = 0;
        for(int i = 0; i < n; i++){
            maxArea = Math.max(maxArea, heights[i] * (nse[i] - pse[i] - 1));
        }

        return maxArea;
    }

    private void nextSmallerElement(int[] arr, int[] nse){
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        for(int i = n-1; i >= 0; i--){
            while(!st.isEmpty() && arr[i] <= arr[st.peek()]){
                st.pop();
            }
            
            nse[i] = st.isEmpty() ? n : st.peek();
            
            st.push(i);
        }
    }

    private void previousSmallerElement(int[] arr, int[] pse){
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }
            pse[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
    }
}
