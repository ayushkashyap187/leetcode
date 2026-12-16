
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int ans = 1;
        int prev = 0;
        int i = 0;
        while (i < n) {
            int j = i;
            while (j + 1 < n && nums[j] <= nums[j + 1]) {
                j++;
            }
            int count = j - i + 1;
            ans = Math.max(ans, Math.min(n, count + 1));
            if (i >= 2 && nums[i - 2] <= nums[i]) {
                ans = Math.max(ans, prev + count);
            }
            if (i >= 1 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, prev + count);
            }
            prev = count;
            i = j + 1;
        }
        return ans;
    }
}
