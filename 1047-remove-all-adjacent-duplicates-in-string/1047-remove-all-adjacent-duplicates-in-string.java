class Solution {
    public String removeDuplicates(String s) {
        Stack<Character>st=new Stack<>();
        for(char c : s.toCharArray()){
            if(!st.empty() && st.peek()==c){
                st.pop();
            }else{
                st.push(c);
            }
        }
        StringBuilder result=new StringBuilder();
        while(!st.empty()){
            result.append(st.pop());
        }
        return result.reverse().toString();
    }
}