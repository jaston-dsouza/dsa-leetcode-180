/*
 * @lc app=leetcode id=169 lang=java
 *
 * [169] Majority Element
 */

// @lc code=start
class Solution {
    public int majorityElement(int[] nums) {

        int n = nums.length;
        int count = 0;
        int el = 0;

        // Moore's voting algorithm
        for (int i = 0; i < n; i++) {
            if (count == 0) {
                // count++;
                el = nums[i];

            }

            if (nums[i] == el) {
                count++;
            } else {
                count--;
            }
        }
        return el;
    }
}
// @lc code=end
