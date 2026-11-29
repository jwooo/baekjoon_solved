import java.util.*;

class Solution {
    public int thirdMax(int[] nums) {
        SortedSet<Integer> set = new TreeSet<>(Collections.reverseOrder());

        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        int answer = 0;

        if (set.size() < 3) {
            answer = set.first();
        } else {
            for (int i = 0; i < 2; i++) {
                set.remove(set.first());
            }

            answer = set.first();
        }

        return answer;
    }
}