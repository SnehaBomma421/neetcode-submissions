class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
        backtrack(0, nums, new ArrayList<>(), res);
        return res;
    }

    public static void backtrack(int idx, int[]nums, List<Integer>curr, List<List<Integer>>res){
        if(idx==nums.length){
            res.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[idx]);
        backtrack(idx+1, nums, curr, res);
        curr.remove(curr.size()-1);
        while(idx+1<nums.length && nums[idx]==nums[idx+1]){
            idx++;
        }
        backtrack(idx+1, nums, curr, res);
    }
}
