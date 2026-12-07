class Solution {
    public boolean isValid(String s) {
        char[] array = s.toCharArray();
        ArrayList<Character> stack = new ArrayList<Character>();

        for(int i = 0; i < array.length; i++){
            
            if(array[i] == '{' || array[i] == '(' || array[i] == '['){
                stack.add(array[i]);
            } else if(array[i] == '}' && stack.size() > 0 &&stack.get(stack.size()-1) == '{'){
                stack.remove(stack.size()-1);
            } else if(array[i] == ']' && stack.size() > 0 && stack.get(stack.size()-1) == '['){
                stack.remove(stack.size()-1);
            } else if(array[i] == ')'&& stack.size() > 0 && stack.get(stack.size()-1) == '(' ){
                stack.remove(stack.size()-1);
            }else {
                return false;
            }
            
            
        }

        if(stack.size() ==0){
        return true;
        } else{
            return false;
        }
        
    }
}
