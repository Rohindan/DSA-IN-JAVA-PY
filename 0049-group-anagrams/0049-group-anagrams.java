class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        List<List<String>> x = new ArrayList<>();
        int index = 0;

        HashMap<String, Integer> map = new HashMap<>();
        for(int i = 0; i < strs.length; i++){
            
            char[] ch = strs[i].toCharArray();
            Arrays.sort(ch);

            String element = String.valueOf(ch);
            if(map.containsKey(element)){
                int idx = map.get(element);
                x.get(idx).add(strs[i]);
            }
            else{
                map.put(element, index);
                x.add(new ArrayList<>());
                x.get(index).add(strs[i]);
                index++;
            }
        }

        return x;
    }
}