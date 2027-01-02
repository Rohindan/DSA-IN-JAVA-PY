class Solution {

    static int calculation(int v1, int v2, String oper){
        if(oper.equals("+")){
            return v1 + v2;
        }
        else if(oper.equals("-")){
            return v1 - v2;
        }
        else if(oper.equals("*")){
            return v1 * v2;
        }
        else{
            return v1 / v2;
        }
    }

    public int evalRPN(String[] tokens) {
        
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < tokens.length; i++){
            
            String str = tokens[i];

            if(str.matches("-?[0-9]+")){
                int x = Integer.parseInt(str);
                st.push(x);
            }
            else if(str.equals("+") || str.equals("-") || str.equals("*") || str.equals("/")){
                int v2 = st.pop();
                int v1 = st.pop();

                int val = calculation(v1, v2, str);
                st.push(val);
            }

        }

        return st.pop();

    }
}