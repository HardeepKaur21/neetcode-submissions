class Solution {
    public int removeElement(int[] nums, int val) {
        int k = 0;
        for(int i = 0; i < nums.length; i++){
            if (nums[i] != val){ //true
                nums[k] = nums[i]; //nums[k] = 0
                k++; //k =1
            }
        }
        System.out.println(k);
        return k;
    }
}