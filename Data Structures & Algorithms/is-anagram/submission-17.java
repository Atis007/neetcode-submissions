class Solution {
    
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;

        int[] m = new int[26];
        for (int i = 0; i < s.length(); i++) {
            m[s.charAt(i) - 'a']++;
            m[t.charAt(i) - 'a']--;
        }

        for (int count : m) {
            if (count != 0)
                return false;
        }

        return true;
    }
}
