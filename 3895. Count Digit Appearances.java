class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        int count = 0;
        for(int i=0;i<nums.length;i++){
            int x = nums[i];
            while(x>0){
                int last = x%10;
                if(last==digit){
                    count++;
                }
                x = x/10;
            }
        }
        return count;
    }
}