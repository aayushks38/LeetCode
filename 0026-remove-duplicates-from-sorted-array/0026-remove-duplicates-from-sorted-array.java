class Solution {
    public int removeDuplicates(int[] nums) {
        int count = 0;
        HashSet<Integer> set = new HashSet<>();
        
        for (int num : nums) {
            if (set.add(num)) {
                nums[count] = num;
                count++;
            }
        }
        
        return count;
    }
}
