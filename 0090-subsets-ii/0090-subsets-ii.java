class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        back(nums, ans, list, 0);
        return ans;
    }

    public void back(int[] nums, List<List<Integer>> ans, List<Integer> list, int i) {
        if (i == nums.length) {
            ans.add(new ArrayList<>(list));
            return;
        }

        // 1. Include nums[i]
        list.add(nums[i]);
        back(nums, ans, list, i + 1);
        list.remove(list.size() - 1);

        // 2. Skip all duplicates of nums[i] before excluding
        while (i + 1 < nums.length && nums[i] == nums[i + 1]) {
            i++;
        }

        // 3. Exclude nums[i]
        back(nums, ans, list, i + 1);
    }
}
