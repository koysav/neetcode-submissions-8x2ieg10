class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        
        int[] arr = new int[128];

        for(int i=0 ; i<s.length(); i++ ){
            char letterS = s.charAt(i);
            int index = letterS;
            int oldS = arr[index];
            arr[index] = oldS+1;

            char letterT =t.charAt(i);
            int indexT = letterT;
            int oldT = arr[indexT];
            arr[indexT] = oldT-1;
        }
        
     
        for(int i=0; i<arr.length; i++){
            int count = arr[i];
            if (count != 0) return false;
        }
         return true;
    }
}