
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        if (n <= 2) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        right[n - 1] = 1;

        for (int i = 1; i < n; i++) {
            left[i] = 2;
        }

        for (int i = 0; i < n - 1; i++) {
            right[i] = 2;
        }

        // Calculate left array
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {

                left[i] = left[i - 1] + 1;
            }
        }

        // Calculate right array
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {

                right[i] = right[i + 1] + 1;
            }
        }

        int ans = Math.max(left[n - 2], right[1]) + 1;

        // Try replacing middle elements
        for (int i = 1; i < n - 1; i++) {

            int len = Math.max(left[i - 1],
                               right[i + 1]) + 1;

            int diff = nums[i + 1] - nums[i - 1];

            if (diff % 2 == 0) {

                int d = diff / 2;

                int l = 1;
                int r = 1;

                if (i > 1 &&
                    nums[i - 1] - nums[i - 2] == d) {
                    l = left[i - 1];
                }

                if (i < n - 2 &&
                    nums[i + 2] - nums[i + 1] == d) {
                    r = right[i + 1];
                }

                len = Math.max(len, l + r + 1);
            }

            ans = Math.max(ans, len);
        }

        return Math.min(n, ans);
    }
}
