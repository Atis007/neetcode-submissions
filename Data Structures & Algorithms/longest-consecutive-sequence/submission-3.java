class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numbers = new HashSet<>();
        int result = 0;
        for(int num : nums){
            numbers.add(num);
        }

        for(int num : numbers){
            if(!numbers.contains(num - 1)){
                int current = num;
                int length = 1;
                while(numbers.contains(current + 1))
                {
                    current++;
                    length++;
                }
                result = Math.max(result, length);
            }
        }
        return result;
    }
}
