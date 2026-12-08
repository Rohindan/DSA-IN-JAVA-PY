class Solution {

    public static int[] Nsl(int[] arr){
        int[] nse = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        st.push(arr.length-1);

        for(int i = arr.length-2; i >= 0; i--){
            while(!st.isEmpty() && arr[i] < arr[st.peek()]){
                int pos = st.peek();
                nse[pos] = i;
                st.pop();
            } 

            st.push(i);
        }

        while(!st.isEmpty()){
            int pos = st.peek();
            nse[pos] = -1;
            st.pop();
        }

        return nse;
    }

    public static int[] Nsr(int[] arr){
        int[] nse = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        st.push(0);

        for(int i = 1; i < arr.length; i++){
            while(!st.isEmpty() && arr[i] < arr[st.peek()]){
                int pos = st.peek();
                nse[pos] = i;
                st.pop();
            }

            st.push(i);
        }

        while(!st.isEmpty()){
            int pos = st.peek();
            nse[pos] = arr.length;
            st.pop();
        }

        return nse;
    }

    public int largestRectangleArea(int[] heights) {
        
        int[] nsl = Nsl(heights);
        int[] nsr = Nsr(heights);

        int maxArea = 0;

        for(int i = 0; i < heights.length; i++){
            int width = nsr[i] - nsl[i] - 1;
            int area = heights[i] * width;
            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
}