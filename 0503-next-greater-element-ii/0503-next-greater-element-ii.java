class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int[] ans = new int[nums.length];
        Stack<Integer> st = new Stack<>();
        st.push(0);
        for(int i = 1; i < nums.length; i++){
            while(!st.isEmpty() && nums[i] > nums[st.peek()]){
                int pos = st.peek();
                ans[pos] = nums[i];
                st.pop();
            }

            st.push(i);
        }

        if(!st.isEmpty()){
            for(int i = 0; i < nums.length; i++){
                while(nums[i] > nums[st.peek()]){
                    int pos = st.peek();
                    ans[pos] = nums[i];
                    st.pop();
                }
            }
        }

        if(!st.isEmpty()){
            while(!st.isEmpty()){
                int pos = st.peek();
                ans[pos] = -1;
                st.pop();
            }
        }
        

        return ans;
    }
}