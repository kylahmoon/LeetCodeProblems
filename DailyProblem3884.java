/* Prompt:
 * Design a function that finds the first matching character at the beginning and end of a string equidistant from each end.
 */

class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        
        for(int i = 0; i < n; i++){
            if(s.charAt(i) == s.charAt(n - i - 1)){
                return i;
            }
        }


        return -1;
    }
}