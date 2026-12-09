class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for(String s : strs){
            String sorted = sortString(s);
            if(map.containsKey(sorted)){
                map.get(sorted).add(s);
            } else {
                List<String> list = new ArrayList<>();
                list.add(s);
                map.put(sorted, list);
            }
        }

        return new ArrayList<>(map.values());
    }
    
    private static String sortString(String str) {

        char[] chars = str.toCharArray();

        Arrays.sort(chars);

        return new String(chars);
    }
}
