class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())
            return false;

        int[] m = new int[26];
        for(char charS : s.toCharArray()){
            m[charS - 'a'] += 1;
        }
        

        for(char charT : t.toCharArray()){
            if(m[charT - 'a'] == 0)
                return false;
            
            m[charT - 'a'] -= 1;
        }
        return true;
    }
}
