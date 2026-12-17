class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        
        int[] nge = new int[nums.length];
        Stack<Integer> st = new Stack<>();
        st.push(nums.length - 1);
        nge[nums.length - 1] = nums.length;

        for(int i = nums.length - 2; i >= 0; i--){
            while(!st.isEmpty() && nums[i] > nums[st.peek()]){
                st.pop();
            }

            if(st.isEmpty()){
                nge[i] = nums.length;
            }
            else{
                nge[i] = st.peek();
            }
            st.push(i);
        }

        int[] max_Sliding_Window = new int[nums.length - k + 1];
        int j = 0;
        for(int i = 0; i <= nums.length - k; i++){
            if(j < i){
                j = i;
            }
            while(nge[j] < i + k){
                j = nge[j];
            }
            max_Sliding_Window[i] = nums[j];
        }
        return max_Sliding_Window;
    }
}