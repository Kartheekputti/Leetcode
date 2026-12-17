class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int left = 0, right = 0;

        for (int x : weights) {
            left = Math.max(left, x);
            right += x;
        }
        while (left < right) {
            int mid = left + (right - left) / 2;
            int count = 1;
            int sum = 0;
            for (int x : weights) {
                if (sum + x > mid) {
                    count++;
                    sum = 0;
                }
                sum += x;
            }
            if (count <= days)
                right = mid;
            else
                left = mid + 1;
        }
        return left;
    }
}   