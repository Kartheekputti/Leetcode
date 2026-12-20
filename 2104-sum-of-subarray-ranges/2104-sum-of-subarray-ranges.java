class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        long maxSum = getMaxSum(nums, n);
        long minSum = getMinSum(nums, n);

        return maxSum - minSum;
    }
    private long getMaxSum(int[] nums, int n) {
        long sum = 0;
        Stack<Integer> st = new Stack<>();
        for (int i=0;i<=n;i++) {
            while (!st.isEmpty() && (i == n || nums[st.peek()] < nums[i])) {
                int mid = st.pop();
                int left = st.isEmpty() ? mid + 1 : mid - st.peek();
                int right = i - mid;
                sum += (long) nums[mid] * left * right;
            }
            st.push(i);
        }
        return sum; }

    private long getMinSum(int[] nums, int n) {
        long sum = 0;
        Stack<Integer> st = new Stack<>();
        for (int i=0;i<=n;i++) {
            while (!st.isEmpty() && (i == n || nums[st.peek()] > nums[i])) {
                int mid = st.pop();
                int left = st.isEmpty() ? mid + 1 : mid - st.peek();
                int right = i - mid;
                sum += (long) nums[mid] * left * right;
            }
            st.push(i);
        }
        return sum;
    }
}