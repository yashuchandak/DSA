class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        Set<Character> chars = new HashSet<>();
        int i=0; 
        int j=0;
        while(j<s.length()) {
            while(j<s.length() && chars.add(s.charAt(j))) {
                j++;
            }
            // Math.max(max, j-i) is a more readable alternative to the ternary expression.
            max = j-i>max ? j-i:max;
            if(j==s.length()) {
                return max;
            }
            while(s.charAt(i)!=s.charAt(j)) {
                chars.remove(s.charAt(i));
                i++;
            }
            i++;
            j++;
        }
        return max;    
    }
}