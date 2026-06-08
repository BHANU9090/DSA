import java.util.HashMap;

class Solution {
    public int[] twoSum(int[] nums, int target) {

    HashMap<Integer, Integer> values = new HashMap<>();
    
    for(int i =0; i<nums.length; i++){
        int findElement = target - nums[i];
        if(values.containsKey(findElement)){
             return new int[]{i, values.get(findElement)};
        }
        values.put(nums[i],i);
    }
    return new int[]{};
    }
}