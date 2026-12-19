class Solution {
    public int[] twoSum(int[] nums, int target) {
        int outArr[] = new int[2];
        for(int i=0;i<nums.length-1;i++){
            int diff = target-nums[i];
            for(int j=i+1;j<nums.length;j++){
                if(nums[j] == diff){
                    outArr[0] = i;
                    outArr[1] = j;
                }
            }
        }
        return outArr;
    }
}
