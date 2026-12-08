
/*
 * @lc app=leetcode id=229 lang=java
 *
 * [229] Majority Element II
 */
import java.util.*;

// @lc code=start
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int cnt1 = 0, cnt2 = 0;
        int el1 = 0, el2 = 0;

        for (int i = 0; i < nums.length; i++) {

            if (cnt1 == 0 && nums[i] != el2) {
                cnt1 = 1;
                el1 = nums[i];
            } else if (cnt2 == 0 && nums[i] != el1) {
                cnt2 = 1;
                el2 = nums[i];
            } else if (nums[i] == el1) {
                cnt1++;
            } else if (nums[i] == el2) {
                cnt2++;
            } else {
                cnt1--;
                cnt2--;
            }
        }

        // Step 2: Verify the candidates
        cnt1 = 0;
        cnt2 = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == el1) {
                cnt1++;
            } else if (nums[i] == el2) {
                cnt2++;
            }
        }

        List<Integer> result = new ArrayList<>();

        if (cnt1 > nums.length / 3) {
            result.add(el1);
        }

        if (cnt2 > nums.length / 3) {
            result.add(el2);
        }

        return result;
    }
}
// @lc code=end
