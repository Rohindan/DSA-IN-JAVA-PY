class Solution {
    public int largestRectangleArea(int[] heights) {

        int[] nsl = new int[heights.length];
        Stack<Integer> st = new Stack<>();
        st.push(0);
        nsl[0] = -1;

        for(int i = 1; i < heights.length; i++){
            while(!st.isEmpty() && heights[i] <= heights[st.peek()]){
                st.pop();
            }

            if(st.isEmpty()){
                nsl[i] = -1;
            }
            else{
                nsl[i] = st.peek();
            }

            st.push(i);
        }

        int[] nsr = new int[heights.length];
        Stack<Integer> str = new Stack<>();
        str.push(heights.length-1);
        nsr[heights.length-1] = heights.length;

        for(int i = heights.length - 2; i >= 0; i--){
            while(!str.isEmpty() && heights[i] <= heights[str.peek()]){
                str.pop();
            }

            if(str.isEmpty()){
                nsr[i] = heights.length;
            }
            else{
                nsr[i] = str.peek();
            }

            str.push(i);
        }

        int maxArea = 0;

        for(int i = 0; i < heights.length; i++){
            int width = nsr[i] - nsl[i] - 1;
            int area = heights[i] * width;
            maxArea = Math.max(maxArea, area);
        }

        return maxArea;

    }
}