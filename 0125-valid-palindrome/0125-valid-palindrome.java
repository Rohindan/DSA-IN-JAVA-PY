class Solution {
    public boolean isPalindrome(String s) {
        
        String str = "";
        boolean result = true;
        for(int i = 0; i < s.length(); i++){
            char ch =  s.charAt(i);
            char letter = Character.toLowerCase(ch);
            
            if(Character.isLetterOrDigit(letter)){
                str += letter;
            }

        }

        int left = 0;
        int right = str.length() - 1;
        for(int i = 0; i < str.length(); i++){
            char ch1 = str.charAt(left);
            char ch2 = str.charAt(right);

            if(ch1 != ch2){
                result = false;
                break;
            }
            else{
                left++;
                right--;
            }
        }

        return result;

    }
}