class Solution {
    public boolean isValid(String s) {
        Stack<Character> opener = new Stack<>();
        if(s.length() <=1){
            return false;
        }
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '['){
                opener.push(s.charAt(i));
            }else{
                
                if(opener.isEmpty()){
                    return false;
                }

                char open = opener.pop();
                char c = s.charAt(i);

                if(c == ')' && open != '(' || c == ']' && open != '[' || c == '}' && open != '{'){
                    return false;
                } 
            }
        }
        return opener.isEmpty();
    }
}
