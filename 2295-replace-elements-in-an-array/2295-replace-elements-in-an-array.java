import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // Map each value currently in nums to its index
        Map<Integer, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            indexMap.put(nums[i], i);
        }

        // Process each replacement [oldVal, newVal]
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = indexMap.get(oldVal);
            nums[idx] = newVal;

            // Remove oldVal and record newVal at the same index
            indexMap.remove(oldVal);
            indexMap.put(newVal, idx);
        }

        return nums;
    }
}