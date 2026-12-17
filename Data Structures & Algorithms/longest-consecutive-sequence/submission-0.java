class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length <= 1) {
            return nums.length;
        }
        Set<Integer> set = new HashSet<>();
        int maxLength = -1;
        int length = 0;

        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        for (int num : set) {
            // check
            if (!set.contains(num - 1)) {
                int next = num; // 1
                length = 1;
    while(set.contains(next+1)){
                    length++;
                    next++;
}
if(length > maxLength){
                    maxLength = length; // maxLength: 1 
	}
            }
        }
        return maxLength;
    }
}
