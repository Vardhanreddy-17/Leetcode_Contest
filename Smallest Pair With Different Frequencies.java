class Solution {
    public int[] minDistinctFreqPair(int[] nums) {
        Map<Integer,Integer> mp = new TreeMap<>();
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;

        // count frequency and find smallest number
        for(int i = 0; i < nums.length; i++){
            min1 = Math.min(min1, nums[i]);
            mp.put(nums[i], mp.getOrDefault(nums[i], 0) + 1);
        }

        // find smallest y with different frequency
        for(int key : mp.keySet()){
            if(key > min1 && mp.get(key) != mp.get(min1)){
                min2 = key;
                break;
            }
        }

        // edge case
        if(min1 == Integer.MAX_VALUE || min2 == Integer.MAX_VALUE){
            return new int[]{-1, -1};
        }

        return new int[]{min1, min2};
    }
}