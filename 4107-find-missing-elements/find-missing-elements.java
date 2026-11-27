import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int minVal = Integer.MAX_VALUE;
        int maxVal = Integer.MIN_VALUE;
        boolean[] present = new boolean[101];

        for (int num : nums) {
            if (num < minVal) minVal = num;
            if (num > maxVal) maxVal = num;
            present[num] = true;
        }

        List<Integer> missing = new ArrayList<>();
        for (int i = minVal; i <= maxVal; i++) {
            if (!present[i]) {
                missing.add(i);
            }
        }

        return missing;
    }
}