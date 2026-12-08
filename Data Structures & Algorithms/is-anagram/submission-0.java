class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())
            return false;

        Map<Character, Integer> m = new HashMap<>();
        for(char charS : s.toCharArray()){
            m.put(charS, m.getOrDefault(charS, 0) + 1);
        }
        

        for(char charT : t.toCharArray()){
            if(!m.containsKey(charT))
                return false;
            
            m.put(charT, m.get(charT) - 1);
            if(m.get(charT) == -1)
                return false;
        }
        return true;
    }
}
