class Solution {
    public List<Integer> findMissingElements(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int n = nums.length;
        List<Integer> nums1 = new ArrayList<>();
        for (int i=0;i<n;i++)
        {
            min = Math.min(nums[i], min);
            max = Math.max(nums[i], max);
        }
        for (int i=0;i<n;i++) 
        {
            map.put(nums[i], 1);
        }
        for (int i=min;i<=max;i++) 
        {
            if (map.getOrDefault(i, 0) == 0) 
            {
                nums1.add(i);
            }
        }
        return nums1;
    }
}
