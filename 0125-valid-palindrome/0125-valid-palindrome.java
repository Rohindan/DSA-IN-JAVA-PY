class Solution {
    public boolean isPalindrome(String s) {
        
        if(s.isBlank()){
            return true;
        }

        String str = "";
        for(int i = 0; i < s.length(); i++){
            char result = s.charAt(i);
            char ch = Character.toLowerCase(result);

            if(Character.isLetterOrDigit(ch)){
                str += String.valueOf(ch);
            }
        }

        if(str.isBlank() || str.isEmpty()){
            return true;
        }
        if(str.length() == 1){
            return true;
        }

        int left = 0; 
        int right = str.length() - 1;
        while(left < right){
            char ch1 = str.charAt(left);
            char ch2 = str.charAt(right);

            if(ch1 != ch2){
                return false;
            }
            else{
                left++;
                right--;
            }
        }

        return true;

    }
}