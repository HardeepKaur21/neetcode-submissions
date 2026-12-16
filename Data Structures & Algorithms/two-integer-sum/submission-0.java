class Solution {
    public int[] twoSum(int[] nums, int target) {
        int B = 0;

        for (int A = 1; A < nums.length; A++) {
            if (nums[A] + nums[B] == target) {
                return new int[] {B, A};
            } else {
                if (A == nums.length - 1) {
                    B++;
                    A = B;
                }
            }
        }

        return new int[] {-1, 01};
    }
}
