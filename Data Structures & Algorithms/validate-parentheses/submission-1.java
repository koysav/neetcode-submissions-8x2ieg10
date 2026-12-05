class Solution {
    public boolean isValid(String s) {
             Deque<Character> queue = new ArrayDeque<>();
        char[] chars = s.toCharArray();
        for(int i = 0 ; i<chars.length; i++){
            char c = chars[i];
            if(c == '(' || c == '{' || c == '[' ){
            queue.push(c);
        }
        else {
             if (queue.isEmpty()) return false;
             char open = queue.pop();
             if ((c == ')' && open != '(') ||
                 (c == '}' && open != '{') ||
                  (c == ']' && open != '[')) {
             return false;
             }
        }
    }
    if (queue.isEmpty()){
        return true;
    }
    return false;
    }
}
