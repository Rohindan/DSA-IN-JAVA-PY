class Solution {
    public int longestConsecutive(int[] nums) {
        HashMap<Integer , Boolean> map = new HashMap<>();

        for(int num : nums){
            map.put(num, true);
        }

        for(int num : nums){
            if(map.containsKey(num - 1)){
                map.put(num, false);
            }
        }

        int max = 0;
        int st = 0;
        for(int num : map.keySet()){
            if(map.get(num) == true){
                int curr = num;
                int count = 1;

                while(map.containsKey(curr + count)){
                    count++;
                }

                if(count > max){
                    max = count;
                    st = curr;
                }
            }
        }


        return max;
    }
}