class Solution {
    public int largestRectangleArea(int[] heights) {
        
        int[] nsl = new int[heights.length];
        Stack<Integer> st1 = new Stack<>();
        st1.push(0);
        nsl[0] = -1;

        for(int i = 1; i < heights.length; i++){
            while(!st1.isEmpty() && heights[i] <= heights[st1.peek()]){
                st1.pop();
            }

            if(st1.isEmpty()){
                nsl[i] = -1;
            }
            else{
                nsl[i] = st1.peek();
            }

            st1.push(i);
        }

        int[] nsr = new int[heights.length];
        Stack<Integer> st2 = new Stack<>();
        st2.push(heights.length-1);
        nsr[heights.length-1] = heights.length;

        for(int i = heights.length-2; i>=0; i--){
            while(!st2.isEmpty() && heights[i] <= heights[st2.peek()]){
                st2.pop();
            }

            if(st2.isEmpty()){
                nsr[i] = heights.length;
            }
            else{
                nsr[i] = st2.peek();
            }

            st2.push(i);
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